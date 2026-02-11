package com.MRIH.internshipFinder.Resouce;

import com.MRIH.internshipFinder.DTO.Request.EtudiantDTO;
import com.MRIH.internshipFinder.DTO.Request.FavoriteWithOfferDTO;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Favorite;
import com.MRIH.internshipFinder.Model.Offre;
import com.MRIH.internshipFinder.Repository.FavoriteRepository;
import com.MRIH.internshipFinder.Service.EtudiantService;
import com.MRIH.internshipFinder.Service.FavoriteService;
import com.MRIH.internshipFinder.Service.OffreService;
import com.MRIH.internshipFinder.security.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/favorites")
@CrossOrigin(origins = "http://localhost", allowCredentials = "true")
public class FavoriteRessource {

    private final FavoriteRepository favoriteRepository;
    private final OffreService offreService ;
    private final JwtService jwtService ;
    private final EtudiantService etudiantService ;


    public FavoriteRessource(FavoriteRepository favoriteRepository, OffreService offreService , EtudiantService etudiantService ,JwtService jwtService) {
        this.favoriteRepository = favoriteRepository;
        this.offreService = offreService ;
        this.etudiantService = etudiantService ;
        this.jwtService = jwtService ;
    }



    // Récupérer tous les favoris
    @GetMapping
    public List<Favorite> getAllFavorites() {
        return favoriteRepository.findAll();
    }

    @GetMapping("/etudiant/{etudiantId}")
    public List<Favorite> getFavoritesByEtudiantId(@PathVariable Long etudiantId) {
        return favoriteRepository.findByEtudiantId(etudiantId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Favorite> getFavoriteById(@PathVariable Long id) {
        Optional<Favorite> favorite = favoriteRepository.findById(id);
        return favorite.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFavorite(@PathVariable Long id) {
        if (favoriteRepository.existsById(id)) {
            favoriteRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/add")
    private ResponseEntity<?> sendOfferToExternalAPI(@RequestBody Long id,  @RequestHeader("Authorization") String authHeader) {
System.out.println(id);

        RestTemplate restTemplate = new RestTemplate();
        ObjectMapper objectMapper = new ObjectMapper(); // Jackson ObjectMapper


        String url = "http://flask:5099/api/searcher/favorite/" + id;
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, null, String.class); // No body
            Offre offre = objectMapper.readValue(response.getBody(), Offre.class);
            Offre offre2 = offreService.createOffre(offre);

            String currentEmail = "";
            try {
                String token = authHeader.substring(7);
                currentEmail = jwtService.extractUsername(token);
            } catch (Exception e) {
                System.out.println(e);
            }

            Etudiant etudiant = etudiantService.findEtudiantByEmail(currentEmail);
            Favorite favorite = new Favorite();
            favorite.setEtudiant(etudiant);
            favorite.setOffre(offre2);
            favorite.setDateAdd(LocalDate.parse(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
                    .atStartOfDay());
            Favorite favorite1 = favoriteRepository.save(favorite);

            return ResponseEntity.ok(offre2);

        } catch (Exception e) {
            System.err.println("Erreur lors de l'envoi de l'offre à l'API externe : " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }

    }
    @GetMapping("/favorites")
    public ResponseEntity<List<FavoriteWithOfferDTO>> getStudentFavorites(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7);
            String currentEmail = jwtService.extractUsername(token);

            Etudiant etudiant = etudiantService.findEtudiantByEmail(currentEmail);
            EtudiantDTO et=new EtudiantDTO(etudiant);
            List<Favorite> favorites = favoriteRepository.findByEtudiant(etudiant);

            List<FavoriteWithOfferDTO> response = favorites.stream()
                    .map(f -> new FavoriteWithOfferDTO(
                            f.getId(),
                            f.getDateAdd(),
                            f.getOffre()
                    ))
                    .collect(Collectors.toList());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
