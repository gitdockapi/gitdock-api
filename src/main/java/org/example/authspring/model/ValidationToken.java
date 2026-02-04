package org.example.authspring.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "validation_token")
public class ValidationToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "token_value", nullable = false, unique = true)
    private String tokenValue;

    @Column(name = "expires_at", nullable = false)
    private Timestamp expiresAt;

    @Column(name = "used")
    private Boolean used = false;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private UserAccount user;

    // ---------- GETTERS ET SETTERS ----------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTokenValue() { return tokenValue; }
    public void setTokenValue(String tokenValue) { this.tokenValue = tokenValue; }

    public Timestamp getExpiresAt() { return expiresAt; }
    public void setExpiresAt(Timestamp expiresAt) { this.expiresAt = expiresAt; }

    public Boolean getUsed() { return used; }
    public void setUsed(Boolean used) { this.used = used; }

    public UserAccount getUser() { return user; }
    public void setUser(UserAccount user) { this.user = user; }
}
