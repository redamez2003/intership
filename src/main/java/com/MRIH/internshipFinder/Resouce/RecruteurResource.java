package com.MRIH.internshipFinder.Resouce;

import com.MRIH.internshipFinder.DTO.Request.EtudiantDTO;
import com.MRIH.internshipFinder.DTO.Request.LoginRecRequest;
import com.MRIH.internshipFinder.DTO.Request.RegisterRecRequest;
import com.MRIH.internshipFinder.DTO.Response.RecruteurLoginResponse;
import com.MRIH.internshipFinder.DTO.Response.RegisterRecResponse;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Recruteur;
import com.MRIH.internshipFinder.Repository.RecruteurRepo;
import com.MRIH.internshipFinder.Service.RecruteurService;
import com.MRIH.internshipFinder.security.JwtService;
import io.jsonwebtoken.MalformedJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/recruteur")
@CrossOrigin(origins = "http://localhost", allowCredentials = "true")
public class RecruteurResource {
    private final RecruteurRepo recruteurRepo;
    private final RecruteurService recService;
    private final JwtService jwtser;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public RecruteurResource(RecruteurService recService, JwtService jwtser,RecruteurRepo recruteurRepo) {
        this.recService = recService;
        this.jwtser = jwtser;
        this.recruteurRepo=recruteurRepo;
    }
    /*@PostMapping("/login")
    public ResponseEntity<?>login(@RequestBody LoginRecRequest loginrec) {
        String email = loginrec.getEmail();
        String pass = loginrec.getPassword();
        try {
            RecruteurLoginResponse rec = recService.login(email, pass);
            return ResponseEntity.ok(rec);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "message", e.getMessage()
            ));

        }
    }*/
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRecRequest loginrec) {
        String email = loginrec.getEmail();
        String pass = loginrec.getPassword();

        try {
            // Trouver le recruteur
            Recruteur recruteur = recruteurRepo.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Email incorrect"));

            // Vérifier le mot de passe
            if (!passwordEncoder.matches(pass, recruteur.getPassword())) {
                throw new RuntimeException("Mot de passe incorrect");
            }

            // Générer le token
            String token = jwtser.generateTokenr(recruteur);

            // Créer la réponse
            Map<String, Object> response = new HashMap<>();
            response.put("email", recruteur.getEmail());
            response.put("token", token);
            response.put("isAuthenticated", true);
            response.put("role", "recruiter");

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "message", e.getMessage()
            ));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRecRequest registerRecRequest) {
        // Vérification que les mots de passe correspondent
        if (!registerRecRequest.getPassword().equals(registerRecRequest.getConfirmPassword())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "message", "Les mots de passe ne correspondent pas."
            ));
        }

        // Création d'un recruteur à partir des données envoyées
        Recruteur recruteur = new Recruteur();
        recruteur.setLibelle(registerRecRequest.getLibelle());
        recruteur.setEmail(registerRecRequest.getEmail());

        // Encodage du mot de passe
        recruteur.setPassword(passwordEncoder.encode(registerRecRequest.getPassword()));

        recruteur.setDomaine(registerRecRequest.getDomaine());
        recruteur.setDateinsc(java.time.LocalDate.now().toString());
        recruteur.setTailleentrep(registerRecRequest.getTailleentrep());
        recruteur.setSitweb(registerRecRequest.getSitweb());
        recruteur.setTypaabonnement(registerRecRequest.getTypaabonnement());
        recruteur.setTel(registerRecRequest.getTel());

        // Enregistrement du recruteur dans la base de données
        Recruteur savedRecruteur = recService.inscrire(recruteur);

        // Préparation de la réponse
        RegisterRecResponse response = new RegisterRecResponse(
                savedRecruteur.getId(),
                savedRecruteur.getLibelle(),
                savedRecruteur.getEmail(),
                savedRecruteur.getDomaine(),
                savedRecruteur.getTailleentrep(),
                savedRecruteur.getSitweb(),
                savedRecruteur.getTypaabonnement(),
                savedRecruteur.getTel()
        );


        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/profile")
    public ResponseEntity<Recruteur> getProfile(@RequestHeader("Authorization") String token) {
        String email = jwtser.extractUsername(token.replace("Bearer ", ""));
        Recruteur recruteur = recruteurRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruteur non trouvé"));
        return ResponseEntity.ok(recruteur);
    }

    @PutMapping("/update")
    public ResponseEntity<Recruteur> updateProfile(
            @RequestHeader("Authorization") String token,
            @RequestBody Recruteur updatedRecruteur) {

        String email = jwtser.extractUsername(token.replace("Bearer ", ""));
        Recruteur recruteur = recruteurRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruteur non trouvé"));

        // Mettez à jour les champs nécessaires
        recruteur.setLibelle(updatedRecruteur.getLibelle());
        recruteur.setTel(updatedRecruteur.getTel());
        // ... autres champs

        if (updatedRecruteur.getPassword() != null && !updatedRecruteur.getPassword().isEmpty()) {
            recruteur.setPassword(passwordEncoder.encode(updatedRecruteur.getPassword()));
        }

        Recruteur savedRecruteur = recruteurRepo.save(recruteur);
        return ResponseEntity.ok(savedRecruteur);
    }
    // RecruteurResource.java
   /* @PostMapping("/search")
    public ResponseEntity<List<EtudiantDTO>> searchStudents(
            @RequestParam(required = false) List<String> competences,
            @RequestParam(required = false) String ville,
            @RequestParam(required = false) String niveauEtude,
            @RequestParam(required = false) Integer anneesExperienceMin,
            @RequestParam(required = false) String domaine
           ) {



        List<Etudiant> etudiants = recService.searchStudents(
                competences,
                ville,
                niveauEtude,
                anneesExperienceMin,
                domaine);


        List<EtudiantDTO> dtos = etudiants.stream()
                .map(EtudiantDTO::new)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }*/

}
