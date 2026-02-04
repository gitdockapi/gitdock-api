package org.example.authspring.model;

import jakarta.persistence.*;

@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_role")
    private Long idRole;

    @Enumerated(EnumType.STRING)
    @Column(name = "name", nullable = false, unique = true)
    private RoleName name;

    // ---------- GETTERS ET SETTERS ----------
    public Long getIdRole() { return idRole; }
    public void setIdRole(Long idRole) { this.idRole = idRole; }

    public RoleName getName() { return name; } // ✅ ajouter ce getter
    public void setName(RoleName name) { this.name = name; } // setter facultatif
}
