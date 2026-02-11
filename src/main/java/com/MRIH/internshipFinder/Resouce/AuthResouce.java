package com.MRIH.internshipFinder.Resouce;

import com.MRIH.internshipFinder.DTO.Request.*;
import com.MRIH.internshipFinder.DTO.Response.DeleteEtudiantResponse;
import com.MRIH.internshipFinder.DTO.Response.LoginResponse;
import com.MRIH.internshipFinder.DTO.Response.RegisterResponse;
import com.MRIH.internshipFinder.Mapper.DeleteEtudiantMapper;
import com.MRIH.internshipFinder.Mapper.EtudiantUpdateMapper;
import com.MRIH.internshipFinder.Mapper.RegisterEtudiantMapper;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Langue;
import com.MRIH.internshipFinder.Service.EtudiantService;
//import com.MRIH.internshipFinder.security.JwtService;
import com.MRIH.internshipFinder.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost", allowCredentials = "true")
public class AuthResouce {


    private final EtudiantService etudiantService;
    private final SearchResource etudiantSearch;
    @Autowired
    private JwtService jwtService;

    @Value("${upload.dir}")
    private String uploadDir;


    public AuthResouce(EtudiantService etudiantService,/*, PasswordEncoder passwordEncoder*/SearchResource etudiantSearch) {

        this.etudiantService = etudiantService;
      //  this.passwordEncoder=passwordEncoder;
        this.etudiantSearch = etudiantSearch;
    }

  @GetMapping("/etudiants/{id}")
  public ResponseEntity<EtudiantDTOF> getEtudiantById(@PathVariable Long id) {
      Etudiant etudiant = etudiantService.findEtudiantById(id);
      if (etudiant == null) {
          return ResponseEntity.notFound().build();
      }
      EtudiantDTOF etudiantDTO = new EtudiantDTOF(etudiant);

      return ResponseEntity.ok(etudiantDTO);
  }
  @PostMapping("/register")
  public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest) {
      System.out.println("Données reçues : " + registerRequest);

      Etudiant etudiant = etudiantService.inscrireEtudiant(registerRequest);
      System.out.println("Etudiant après mappage : " + etudiant);

      RegisterResponse response = RegisterEtudiantMapper.toRegisterResponse(etudiant);
      return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

    @GetMapping("/email/{email}")
    public Etudiant getEtudiantByEmail(@PathVariable String email) {
        return etudiantService.findEtudiantByEmail(email);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            LoginResponse response = etudiantService.loginEtudiant(

                    loginRequest.getEmail(),
                    loginRequest.getPassword()
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateUser(
            @RequestBody UpdateUserRequest updateRequest,
            @RequestHeader("Authorization") String authHeader) {

        try {
            String token = authHeader.substring(7);
            String currentEmail = jwtService.extractUsername(token);

            Map<String, Object> result = etudiantService.updateUser(currentEmail, updateRequest);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Mise à jour réussie");
            response.put("user", result.get("etudiant"));

            if (result.containsKey("newToken")) {
                response.put("newToken", result.get("newToken"));
            }

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }
    @DeleteMapping("/delete")
    public ResponseEntity<DeleteEtudiantResponse> deleteUser(@RequestBody DeleteEtudiantRequest request) {
        try {
            Etudiant etudiant = etudiantService.findEtudiantByEmail(request.getEmail());
            if (etudiant == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(DeleteEtudiantMapper.toResponse("Utilisateur non trouvé",false));
            }

            etudiantService.deleteEtudiant(etudiant.getId());

            return ResponseEntity.ok(DeleteEtudiantMapper.toResponse("Utilisateur supprimé avec succès",true));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(DeleteEtudiantMapper.toResponse("Erreur : " + e.getMessage(),false));
        }
    }
    @PutMapping("/complete-profile")
    public ResponseEntity<?> completeProfile(@RequestBody UpdateEtudiantRequest updateRequest) {
        try {
            Etudiant etudiant = etudiantService.findEtudiantByEmail(updateRequest.getEmail());
            if (etudiant == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "message", "Utilisateur non trouvé"
                ));
            }

            etudiant.setVille(updateRequest.getVille());
            etudiant.setDomaine(updateRequest.getDomaine());

            etudiant.setImg_url(updateRequest.getPhoto());
            etudiant.setNationalite(updateRequest.getNationalite());

            etudiant.setNumeroDeTelephone(updateRequest.getTel());
            Etudiant updatedEtudiant = etudiantService.saveEtudiant(etudiant);
            return ResponseEntity.ok(updatedEtudiant);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "error", e.getMessage()
            ));
        }
    }
    @PostMapping("/{id}/competences")
    public ResponseEntity<Etudiant> addCompetence(
            @PathVariable Long id,
            @RequestBody CompetenceRequest request) {
        return ResponseEntity.ok(etudiantService.addCompetence(id, request));
    }

    @PostMapping("/{id}/experiences")
    public ResponseEntity<Etudiant> addExperience(
            @PathVariable Long id,
            @RequestBody ExperienceDTO request) {
        return ResponseEntity.ok(etudiantService.addExperience(id, request));
    }
    @PostMapping("/{id}/educations")
    public ResponseEntity<Etudiant> addEducation(
            @PathVariable Long id,
            @RequestBody EducationDTO request) {
        return ResponseEntity.ok(etudiantService.addeducation(id, request));
    }

    @PostMapping("/{id}/langues")
    public ResponseEntity<Etudiant> addLangue(
            @PathVariable Long id,
            @RequestBody LangueDTO request) {
        return ResponseEntity.ok(etudiantService.addLangue(id, request));
    }

    @DeleteMapping("/{id}/competences/{competenceId}")
    public ResponseEntity<Void> removeCompetence(
            @PathVariable Long id,
            @PathVariable Long competenceId) {
        etudiantService.removeCompetence(id, competenceId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/experiences/{experienceId}")
    public ResponseEntity<Void> removeExperience(
            @PathVariable Long id,
            @PathVariable Long experienceId) {
        etudiantService.removeExperience(id, experienceId);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/experiences/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExperience(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        etudiantService.deleteExperienceSecurely(id, userDetails.getUsername());
    }
    @DeleteMapping("/educations/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEducation(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        etudiantService.deleteEducationSecurely(id, userDetails.getUsername());
    }

    /*@DeleteMapping("/{id}/langues/{langueId}")
    public ResponseEntity<Void> removeLangue(
            @PathVariable Long id,
            @PathVariable Long langueId) {
        etudiantService.removeLangue(id, langueId);
        return ResponseEntity.noContent().build();
    }*/
    @DeleteMapping("/langues/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLangue(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        etudiantService.deleteLangueSecurely(id, userDetails.getUsername());
    }
    @PutMapping("/langues/{id}")
    @Transactional
    public ResponseEntity<LangueDTOF> updateNiveauLangue(
            @PathVariable Long id,
             @RequestBody UpdateLangueRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        LangueDTOF updatedLangue = etudiantService.updateNiveauLangue(
                id,
                request.getNiveau(),
                userDetails.getUsername()
        );

        return ResponseEntity.ok(updatedLangue);
    }
    @PutMapping("/experiences/{id}")
    public ResponseEntity<ExperienceDTOF> updateExperience(
            @PathVariable Long id,
            @RequestBody UpdateExpRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        ExperienceDTOF updateExp = etudiantService.updateExperience(
                id,
                userDetails.getUsername(),  // emailEtudiant
                request.getEntreprise(),
                request.getTitre(),
                request.getDateDebut(),
                request.getDateFin(),
                request.getDescription()
        );
        return ResponseEntity.ok(updateExp);
    }
    @PutMapping("/{studentId}/educations/{educationId}")
    @Transactional
    public ResponseEntity<EducationDTOF> updateEducation(
            @PathVariable Long studentId,
            @PathVariable Long educationId,
            @RequestBody UpdateEduRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        EducationDTOF updatedEdu = etudiantService.updateEducation(
                educationId,
                userDetails.getUsername(),
                request.getEtablissement(),
                request.getDiplome(),
                request.getSpecialisation(),
                request.getDate_de_diplomation()
        );
        return ResponseEntity.ok(updatedEdu);
    }
   /* @PostMapping("/etudiants/{studentId}/educations")
    @Transactional
    public ResponseEntity<EducationDTOF> addEducation(
            @PathVariable Long studentId,
            @RequestBody CreateEduRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        EducationDTOF newEdu = etudiantService.addEducation(
                studentId,
                userDetails.getUsername(),
                request.getEtablissement(),
                request.getDiplome(),
                request.getSpecialisation(),
                request.getDate_de_diplomation()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(newEdu);
    }*/
   @GetMapping("/etudiant")
   public ResponseEntity<List<EtudiantDTO>> getAllEtudiants() {
       List<Etudiant> etudiants = etudiantService.findAllEtudiants();

       List<EtudiantDTO> etudiantDTOs = etudiants.stream()
               .map(EtudiantDTO::new)
               .collect(Collectors.toList());

       return ResponseEntity.ok(etudiantDTOs);
   }
    @GetMapping("/search/domaine")
    public ResponseEntity<List<Etudiant>> searchByDomaine(
            @RequestParam String domaine) {

        List<Etudiant> etudiants = etudiantService.searchByDomaine(domaine);

        if (etudiants.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(etudiants);
    }

}

