package com.itassistant.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "senha_hash", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "perfil", nullable = false)
    private Role role;

    @Column(name = "departamento", length = 80)
    private String department;

    @Column(name = "criado_em", nullable = false)
    private java.time.Instant createdAt = java.time.Instant.now();

    /** Construtor exigido pelo JPA. */
    protected User() {
    }

    /** Cria um usuário com a senha já criptografada. */
    public User(String name, String email, String passwordHash, Role role) {
        this(name, email, passwordHash, role, null);
    }

    /** Cria usuário com setor de trabalho. */
    public User(String name, String email, String passwordHash, Role role, String department) {
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.department = department;
    }

    /** Identificador. */
    public Long getId() { return id; }

    /** Nome exibido. */
    public String getName() { return name; }

    /** Senha criptografada. */
    public String getPasswordHash() { return passwordHash; }

    /** Perfil de acesso. */
    public Role getRole() { return role; }

    /** Setor de trabalho. */
    public String getDepartment() { return department; }
}
