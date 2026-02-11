package com.MRIH.internshipFinder.Service;

import com.MRIH.internshipFinder.Model.PasswordResetToken;
import com.MRIH.internshipFinder.Repository.PasswordResetTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

@Service
public class PasswordResetService {

    @Autowired
    private PasswordResetTokenRepository tokenRepository;

    @Autowired
    private EmailService emailService;

    public void createPasswordResetTokenForEmail(String email) {
        String token = UUID.randomUUID().toString();
        PasswordResetToken myToken = new PasswordResetToken();
        myToken.setEmail(email);
        myToken.setToken(token);
        myToken.setExpiryDate(calculateExpiryDate(24 * 60)); // 24 heures

        tokenRepository.save(myToken);

        String resetLink = "http://votreapplication.com/reset-password?token=" + token;
        emailService.sendPasswordResetEmail(email, resetLink);
    }

    private Date calculateExpiryDate(int expiryTimeInMinutes) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.MINUTE, expiryTimeInMinutes);
        return cal.getTime();
    }

    public boolean validatePasswordResetToken(String token) {
        PasswordResetToken passToken = tokenRepository.findByToken(token);
        return passToken != null && !isTokenExpired(passToken);
    }

    private boolean isTokenExpired(PasswordResetToken passToken) {
        return passToken.getExpiryDate().before(new Date());
    }
    public String createPasswordResetToken(String email) {
        String token = UUID.randomUUID().toString();
        PasswordResetToken myToken = new PasswordResetToken();
        myToken.setEmail(email);
        myToken.setToken(token);
        myToken.setExpiryDate(calculateExpiryDate(24 * 60));
        tokenRepository.save(myToken);
        return token;
    }

    public String getEmailByToken(String token) {
        PasswordResetToken passToken = tokenRepository.findByToken(token);
        if (passToken == null) {
            throw new RuntimeException("Token invalide");
        }
        return passToken.getEmail();
    }

    public void updatePassword(String email, String newPassword) {
        // Implémentez cette méthode selon votre modèle User
        // Exemple: userRepository.updatePassword(email, encode(newPassword));
    }
    @Transactional
    public void deleteToken(String token) {
        tokenRepository.deleteByToken(token);
    }
}