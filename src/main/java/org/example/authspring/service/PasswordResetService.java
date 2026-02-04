package org.example.authspring.service;

import org.example.authspring.model.PasswordResetToken;
import org.example.authspring.model.UserAccount;
import org.example.authspring.repository.PasswordResetTokenRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class PasswordResetService {

    private final PasswordResetTokenRepository tokenRepo;

    public PasswordResetService(PasswordResetTokenRepository tokenRepo) {
        this.tokenRepo = tokenRepo;
    }

    @Transactional
    public PasswordResetToken createToken(UserAccount user) {
        // Supprimer les anciens tokens de l’utilisateur
        tokenRepo.deleteByUserIdUser(user.getIdUser());

        // Créer un nouveau token
        PasswordResetToken token = new PasswordResetToken();
        token.setUser(user);
        token.setTokenValue(UUID.randomUUID().toString());
        token.setExpiresAt(new Timestamp(System.currentTimeMillis() + 3600 * 1000)); // 1h
        token.setUsed(false);

        return tokenRepo.save(token); // <-- save() dans la transaction
    }

    public boolean validateToken(String tokenValue) {
        return tokenRepo.findByTokenValue(tokenValue)
                .filter(t -> !t.getUsed() && t.getExpiresAt().after(new Timestamp(System.currentTimeMillis())))
                .isPresent();
    }

    @Transactional
    public void markTokenAsUsed(PasswordResetToken token) {
        token.setUsed(true);
        tokenRepo.save(token); // <-- save() dans la transaction
    }

    public PasswordResetToken getTokenByValue(String tokenValue) {
        return tokenRepo.findByTokenValue(tokenValue)
                .orElseThrow(() -> new RuntimeException("Token invalide"));
    }
}
