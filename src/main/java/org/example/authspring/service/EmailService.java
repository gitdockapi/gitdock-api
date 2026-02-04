package org.example.authspring.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    // Thread-safe
    private final Map<String, String> verificationCodes = new ConcurrentHashMap<>();

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // -------------------------
    // Email d'activation de compte
    // -------------------------
    public void sendActivationEmail(String to, String token) {
        String link = "http://localhost:8080/api/auth/confirm?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("maryamloukili78@gmail.com");
        message.setTo(to);
        message.setSubject("Activation de votre compte GitDock");
        message.setText(
                "Bonjour,\n\n" +
                        "Cliquez sur ce lien pour activer votre compte :\n" +
                        link +
                        "\n\nMerci !"
        );

        mailSender.send(message);
    }

    // -------------------------
    // Email réinitialisation mot de passe
    // -------------------------
    public void sendPasswordResetEmail(String toEmail, String token) {
        String resetLink = "http://localhost:5173/reset-password?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("maryamloukili78@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Réinitialisation de votre mot de passe GitDock");
        message.setText(
                "Bonjour,\n\n" +
                        "Cliquez ici pour réinitialiser votre mot de passe :\n" +
                        resetLink +
                        "\n\nMerci !"
        );

        mailSender.send(message);
    }

    // -------------------------
    // Email de vérification
    // -------------------------
    public void sendVerificationEmail(String toEmail) {
        String code = UUID.randomUUID().toString().substring(0, 6);
        verificationCodes.put(toEmail, code);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("maryamloukili78@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Vérification de votre email GitDock");
        message.setText(
                "Bonjour,\n\n" +
                        "Voici votre code de vérification : " + code +
                        "\n\nMerci !"
        );

        mailSender.send(message);
    }

    // -------------------------
    // Vérifier code email
    // -------------------------
    public boolean verifyCode(String email, String code) {
        String storedCode = verificationCodes.get(email);

        if (storedCode != null && storedCode.equals(code)) {
            verificationCodes.remove(email); // ✅ supprimer après succès
            return true;
        }
        return false;
    }
}
