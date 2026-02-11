package com.MRIH.internshipFinder.Resouce;

import com.MRIH.internshipFinder.DTO.Request.ForgotPasswordRequest;
import com.MRIH.internshipFinder.Service.EmailService;
import com.MRIH.internshipFinder.Service.EtudiantService;
import com.MRIH.internshipFinder.Service.PasswordResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@RestController
@RequestMapping("/email")
public class PasswordResetController {

    @Autowired
    private PasswordResetService passwordResetService;
    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private EmailService emailService;


    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        try {
            // 1. Vérifier si l'email existe dans la base de données
            if (!etudiantService.userExists(request.getEmail())) {
                // Pour des raisons de sécurité, on ne révèle pas que l'email n'existe pas
                return ResponseEntity.ok().body(
                        Map.of("message", "Si cet email existe, un lien de réinitialisation a été envoyé")
                );
            }

            // 2. Générer et sauvegarder le token
            String token = passwordResetService.createPasswordResetToken(request.getEmail());

            // 3. Construire le lien de réinitialisation
           /// String resetLink = "http://localhost:3000/new-password?token=" + token;
            String resetLink = "http://localhost/new-password?token="
                    + URLEncoder.encode(token, StandardCharsets.UTF_8);
            // 4. Envoyer l'email
            emailService.sendPasswordResetEmail(request.getEmail(), resetLink);

            return ResponseEntity.ok().body(
                    Map.of("message", "Si cet email existe, un lien de réinitialisation a été envoyé")
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "Erreur lors du traitement de la demande: " + e.getMessage())
            );
        }
    }
    // Endpoint pour valider le token
  /*  @GetMapping("/validate-reset-token")
    public ResponseEntity<?> validateResetToken(@RequestParam String token) {
        boolean isValid = passwordResetService.validatePasswordResetToken(token);
        return isValid
                ? ResponseEntity.ok().body("Token valide")
                : ResponseEntity.badRequest().body("Token invalide ou expiré");
    }*/
////////////////////////////////////////////////
    /*@PostMapping("/reset-password/{token}")
    public ResponseEntity<?> resetPassword(
            @RequestParam String token,
            @RequestParam String newPassword) {

        if (!passwordResetService.validatePasswordResetToken(token)) {
            return ResponseEntity.badRequest().body("Token invalide ou expiré");
        }

        try {
            String email = passwordResetService.getEmailByToken(token);

            etudiantService.updatePassword(email, newPassword);

            passwordResetService.deleteToken(token);

            return ResponseEntity.ok().body("Mot de passe réinitialisé avec succès");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erreur lors de la réinitialisation: " + e.getMessage());
        }
    }*/
    ////////////////////////
   /* @PostMapping("/reset-password/{token}")
    public ResponseEntity<?> resetPassword(
            @PathVariable String token,
            @RequestBody Map<String, String> request) {

        String newPassword = request.get("newPassword");

        if (!passwordResetService.validatePasswordResetToken(token)) {
            return ResponseEntity.badRequest().body("Token invalide ou expiré");
        }

        try {
            String email = passwordResetService.getEmailByToken(token);
            etudiantService.updatePassword(email, newPassword);
            passwordResetService.deleteToken(token);
            return ResponseEntity.ok().body("Mot de passe réinitialisé avec succès");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erreur lors de la réinitialisation: " + e.getMessage());
        }
    }*/
    // PasswordResetController.java

    // Endpoint de validation du token
    @GetMapping("/validate-reset-token")
    public ResponseEntity<Map<String, Object>> validateResetToken(@RequestParam String token) {
        try {
            boolean isValid = passwordResetService.validatePasswordResetToken(token);
            return ResponseEntity.ok().body(Map.of(
                    "valid", isValid,
                    "message", isValid ? "Token valide" : "Token invalide"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "valid", false,
                    "error", "Erreur serveur: " + e.getMessage()
            ));
        }
    }

    // Endpoint de réinitialisation
    @PostMapping("/reset-password/{token}")
    public ResponseEntity<Map<String, Object>> resetPassword(
            @PathVariable String token,
            @RequestBody Map<String, String> request) {
        try {
            // 1. Validation
            if (!request.get("newPassword").equals(request.get("confirmPassword"))) {
                return ResponseEntity.badRequest().body(Map.of(
                        "success", false,
                        "error", "Les mots de passe ne correspondent pas"
                ));
            }

            // 2. Réinitialisation
            String email = passwordResetService.getEmailByToken(token);
            etudiantService.updatePassword(email, request.get("newPassword"));
            passwordResetService.deleteToken(token);

            return ResponseEntity.ok().body(Map.of(
                    "success", true,
                    "message", "Mot de passe réinitialisé avec succès"
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "success", false,
                    "error", "Erreur serveur: " + e.getMessage()
            ));
        }
    }
}