package com.itassistant.model;

import com.itassistant.ai.router.AiEngine;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "conversas")
public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id", nullable = false)
    private Long userId;

    @Column(name = "titulo", nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "mecanismo", nullable = false)
    private AiEngine engine;

    @Column(name = "criado_em", nullable = false)
    private Instant createdAt = Instant.now();

    /** Construtor exigido pelo JPA. */
    protected Conversation() {
    }

    /** Abre uma conversa ligada a um único mecanismo de IA. */
    public Conversation(Long userId, String title, AiEngine engine) {
        this.userId = userId;
        this.title = title;
        this.engine = engine;
    }

    /** Identificador. */
    public Long getId() { return id; }

    /** Título exibido no histórico. */
    public String getTitle() { return title; }

    /** Mecanismo usado na conversa. */
    public AiEngine getEngine() { return engine; }

    /** Data de criação. */
    public Instant getCreatedAt() { return createdAt; }
}
