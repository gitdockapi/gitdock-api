package org.example.authspring.service;

import org.example.authspring.model.UserAccount;
import org.example.authspring.model.Role;
import org.example.authspring.model.RoleName;
import org.example.authspring.model.ValidationToken;
import org.example.authspring.repository.RoleRepository;
import org.example.authspring.repository.UserAccountRepository;
import org.example.authspring.repository.ValidationTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserAccountRepository userRepo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private ValidationTokenRepository tokenRepo;

    @Autowired
    private EmailService emailService;

    // ---------------------------
    // ---------------------------
// Inscription
// ---------------------------
    public UserAccount registerUser(UserAccount user) {

        if(userRepo.existsByEmail(user.getEmail()))
            throw new RuntimeException("Email déjà utilisé");
        if(userRepo.existsByUsername(user.getUsername()))
            throw new RuntimeException("Nom d'utilisateur déjà utilisé");

        user.setIsEnabled(false);

        Optional<Role> userRole = roleRepo.findByName(RoleName.USER);
        Set<Role> roles = new HashSet<>();
        roles.add(userRole.orElseThrow(() -> new RuntimeException("Role USER introuvable")));
        user.setRoles(roles);

        UserAccount savedUser = userRepo.save(user);

        ValidationToken token = new ValidationToken();
        token.setUser(savedUser);
        token.setTokenValue(UUID.randomUUID().toString());
        token.setExpiresAt(Timestamp.from(Instant.now().plusSeconds(24 * 3600))); // 24h
        tokenRepo.save(token);

        // Envoi de l'email avec la nouvelle méthode
        emailService.sendActivationEmail(user.getEmail(), token.getTokenValue());

        return savedUser;
    }

    // ---------------------------
    // Confirmation du token
    // ---------------------------
    public String confirmToken(String tokenValue) {
        ValidationToken token = tokenRepo.findByTokenValue(tokenValue)
                .orElseThrow(() -> new RuntimeException("Token invalide"));

        if(token.getUsed())
            throw new RuntimeException("Token déjà utilisé");
        if(token.getExpiresAt().before(Timestamp.from(Instant.now())))
            throw new RuntimeException("Token expiré");

        UserAccount user = token.getUser();
        user.setIsEnabled(true);
        userRepo.save(user);

        token.setUsed(true);
        tokenRepo.save(token);

        return "Compte activé avec succès !";
    }

    // ---------------------------
    // Login avec mot de passe en clair
    // ---------------------------
    public void login(String email, String password) {
        UserAccount user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email incorrect"));

        if(!user.getPasswordHash().equals(password))
            throw new RuntimeException("Mot de passe incorrect");
        if(!user.getIsEnabled())
            throw new RuntimeException("Compte non activé. Vérifiez votre email.");
        if(user.getAccountLocked())
            throw new RuntimeException("Compte verrouillé");
    }

    // ---------------------------
    // Retrouver utilisateur par email
    // ---------------------------
    public UserAccount findByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    // ---------------------------
    // Sauvegarder utilisateur (pour reset mot de passe)
    // ---------------------------
    public UserAccount save(UserAccount user) {
        return userRepo.save(user);
    }
}
