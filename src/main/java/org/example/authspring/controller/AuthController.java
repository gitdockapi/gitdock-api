package org.example.authspring.controller;

import org.example.authspring.dto.LoginRequest;
import org.example.authspring.model.PasswordResetToken;
import org.example.authspring.model.UserAccount;
import org.example.authspring.security.JwtUtil;
import org.example.authspring.service.EmailService;
import org.example.authspring.service.PasswordResetService;
import org.example.authspring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordResetService passwordResetService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    // ==========================
    // INSCRIPTION
    // ==========================
    @PostMapping("/register")
    public String register(@RequestBody UserAccount user) {
        try {
            UserAccount savedUser = userService.registerUser(user);
            return "Inscription réussie ! Vérifiez votre email pour activer le compte.";
        } catch (RuntimeException e) {
            return "Erreur : " + e.getMessage();
        }
    }

    // ==========================
    // CONFIRMATION EMAIL
    // ==========================
    @GetMapping("/confirm")
    public String confirm(@RequestParam("token") String token) {
        try {
            return userService.confirmToken(token);
        } catch (RuntimeException e) {
            return "Erreur : " + e.getMessage();
        }
    }

    // ==========================
    // LOGIN (avec JWT)
    // ==========================
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest loginRequest) {
        try {
            userService.login(loginRequest.getEmail(), loginRequest.getPassword());
            String token = jwtUtil.generateToken(loginRequest.getEmail());
            return Map.of(
                    "status", "OK",
                    "token", token
            );
        } catch (RuntimeException e) {
            return Map.of(
                    "status", "ERROR",
                    "message", e.getMessage()
            );
        }
    }

    // ==========================
    // MOT DE PASSE OUBLIÉ
    // ==========================
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");

        try {
            UserAccount user = userService.findByEmail(email);
            PasswordResetToken token = passwordResetService.createToken(user);

            // Envoi email via ton EmailService
            emailService.sendPasswordResetEmail(user.getEmail(), token.getTokenValue());
        } catch (RuntimeException e) {
            // Ne rien faire pour ne pas révéler si l'email existe ou non
        }

        return "Si cet email existe, un lien de réinitialisation a été envoyé.";
    }

    // ==========================
    // RÉINITIALISATION MOT DE PASSE
    // ==========================
    @PostMapping("/reset-password")
    public String resetPassword(@RequestBody Map<String, String> request) {
        try {
            String tokenValue = request.get("token");
            String newPassword = request.get("newPassword");

            PasswordResetToken resetToken = passwordResetService.getTokenByValue(tokenValue);

            if (!passwordResetService.validateToken(tokenValue)) {
                return "Erreur : Token invalide ou expiré";
            }

            UserAccount user = resetToken.getUser();
            user.setPasswordHash(newPassword); // ou BCrypt si tu l'utilises
            userService.save(user);

            passwordResetService.markTokenAsUsed(resetToken);

            return "Mot de passe réinitialisé avec succès !";
        } catch (RuntimeException e) {
            return "Erreur : " + e.getMessage();
        }
    }

    // ==========================
    // VÉRIFICATION EMAIL SANS INSCRIPTION
    // ==========================
    @PostMapping("/verify-email")
    public String verifyEmail(@RequestBody Map<String, String> request) {
        String email = request.get("email");

        emailService.sendVerificationEmail(email);

        return "Si l'adresse existe, un code de vérification a été envoyé.";
    }
    @GetMapping("/test-email")
    public String testEmail() {
        try {
            emailService.sendActivationEmail("tonemail@gmail.com", "test-token");
            return "Email de test envoyé ! Vérifie ta boîte Gmail.";
        } catch (Exception e) {
            e.printStackTrace();
            return "Erreur email : " + e.getMessage();
        }
    }


}
