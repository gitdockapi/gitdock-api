package org.example.authspring.repository;

import org.example.authspring.model.Token;
import org.example.authspring.model.TokenTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

    Optional<Token> findByTokenValue(String tokenValue);

    List<Token> findAllByUserIdUserAndRevokedFalseAndExpiresAtAfter(Long userId, Timestamp now);

    void deleteAllByUserIdUser(Long userId);

    List<Token> findByTokenTypeAndUserIdUser(TokenTypeEnum tokenType, Long userId);
}
