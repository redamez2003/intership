package com.MRIH.internshipFinder.Service;

import com.MRIH.internshipFinder.Repository.EtudiantRepo;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    @Autowired
    private EtudiantRepo etudiantRepository;
    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Autowired
    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendPasswordResetEmail(String toEmail, String token) {
        String subject = "Réinitialisation de votre mot de passe - InternshipFinder";
        String resetLink =  token;

        String body = "Bonjour,\n\n"
                + "Vous avez demandé à réinitialiser votre mot de passe. Veuillez cliquer sur le lien suivant :\n"
                + resetLink + "\n\n"
                + "Ce lien expirera dans 24 heures.\n\n"
                + "Si vous n'avez pas fait cette demande, veuillez ignorer cet email.\n\n"
                + "Cordialement,\n"
                + "L'équipe InternshipFinder";

        sendSimpleEmail(toEmail, subject, body);
    }

    private void sendSimpleEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

}