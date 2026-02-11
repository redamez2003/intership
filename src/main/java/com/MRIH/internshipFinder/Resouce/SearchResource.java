package com.MRIH.internshipFinder.Resouce;

import com.MRIH.internshipFinder.DTO.Request.EtudiantDTO;
import com.MRIH.internshipFinder.Mapper.OffreMapper;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Offre;
import com.MRIH.internshipFinder.Model.Search;
import com.MRIH.internshipFinder.Service.EtudiantService;
import com.MRIH.internshipFinder.Service.RedisCacheService;
import com.MRIH.internshipFinder.Service.SearchService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/search")
@CrossOrigin(origins = "http://localhost", allowCredentials = "true")
public class SearchResource {
    @Autowired
    private SearchService searchService;
    private final OffreMapper offreMapper;
    private final RedisCacheService redisCacheService;


    public SearchResource(OffreMapper offreMapper,RedisCacheService redisCacheService) {
        this.offreMapper = offreMapper;
        this.redisCacheService = redisCacheService;

    }


 @PostMapping("/perform/{query}/{id}")
 public ResponseEntity<String> envoyerEtudiantEtQuery(@PathVariable String query, @PathVariable Long id) {
     System.out.print("Requête reçue : query={}, id={}"+query+id);
     String cacheKey = "recommandations:etudiant:" + id;

     try{
         Object cachedResponse = redisCacheService.getFromCache(cacheKey);
         if (cachedResponse != null) {
             return ResponseEntity.ok("Réponse du cache : " + cachedResponse);
         }
     }catch (Exception e){
         e.getMessage();
     }


     Etudiant etudiant = etus.findEtudiantById(id);

     if (etudiant == null) {
         return ResponseEntity.status(400).body("L'étudiant avec l'ID " + id + " n'a pas été trouvé");
     }

     searchService.performSearch(query, etudiant);

     EtudiantDTO etudiantDTO = new EtudiantDTO(etudiant);

     RestTemplate restTemplate = new RestTemplate();
     String url = "http://flask:5099/api/searcher/search";

     HttpHeaders headers = new HttpHeaders();
     headers.setContentType(MediaType.APPLICATION_JSON);

     Map<String, Object> requestBody = new HashMap<>();
     requestBody.put("search_term", query);
     requestBody.put("student", etudiantDTO);

     HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);




     try {
         ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
         List<Offre> offres = offreMapper.mapJsonToOffres(response.getBody());
         ObjectMapper objectMapper = new ObjectMapper();
         String offresJson = objectMapper.writeValueAsString(offres);
         try {
             redisCacheService.saveToCache(cacheKey, offresJson, 3600); // 3600 secondes = 1 heure
         } catch (Exception e) {
             System.err.println("Erreur de sauvegarde dans Redis: " + e.getMessage());
         }
         return ResponseEntity.ok(offresJson);
     } catch (Exception e) {
         return ResponseEntity.status(500).body("Erreur lors de l'envoi des données à l'API externe : " + e.getMessage());
     }
 }

    @GetMapping("/history")
    public List<Search> getSearchHistory(@RequestBody Etudiant etudiant) {
        return searchService.getSearchHistory(etudiant);
    }

    @DeleteMapping("/delete/{searchId}")
    public void deleteSearch(@PathVariable Long searchId) {
        searchService.deleteSearch(searchId);
    }

    @Autowired
    private EtudiantService etus;

    @PostMapping("/recommandations/{id}")
    public ResponseEntity<String> envoyerEtudiantVersAutreAPI(@PathVariable Long id) {
        Etudiant etudiant = etus.findEtudiantById(id);
        String cacheKey = "recommandations:etudiant:" + id;

        // 1. Vérifier d'abord le cache Redis
        try {
            Object cachedResponse = redisCacheService.getFromCache(cacheKey);
            if (cachedResponse != null) {
                return ResponseEntity.ok("Réponse du cache : " + cachedResponse.toString());
            }
        } catch (Exception e) {
            System.err.println("Erreur d'accès au cache Redis: " + e.getMessage());
            // On continue même si Redis échoue
        }
        if (etudiant == null) {
            return ResponseEntity.status(404).body("Étudiant non trouvé");
        }

        EtudiantDTO etudiantDTO = new EtudiantDTO(etudiant);
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPayload;

        try {
            jsonPayload = objectMapper.writeValueAsString(etudiantDTO);
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(500).body("Erreur lors de la conversion en JSON : " + e.getMessage());
        }

        RestTemplate restTemplate = new RestTemplate();
        String url = "http://flask:5099/api/recommendations/jobs";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<EtudiantDTO> request = new HttpEntity<>(etudiantDTO, headers);
        System.out.println("JSON envoyé à l'API : " + jsonPayload);


        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            List<Offre> offres = offreMapper.mapJsonToOffres(response.getBody());
            String offresJson = objectMapper.writeValueAsString(offres);
           try {
                redisCacheService.saveToCache(cacheKey, offresJson, 3600); // 3600 secondes = 1 heure
            } catch (Exception e) {
                System.err.println("Erreur de sauvegarde dans Redis: " + e.getMessage());
            }
            return ResponseEntity.ok(offresJson);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur lors de l'envoi des données : " + e.getMessage());
        }
    }


}
