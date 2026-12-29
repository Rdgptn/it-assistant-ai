package com.itassistant.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "documentos")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false)
    private String title;

    @Column(name = "conteudo", nullable = false, columnDefinition = "text")
    private String content;

    @Column(name = "criado_por")
    private Long createdBy;

    @Column(name = "criado_em", nullable = false)
    private Instant createdAt = Instant.now();

    /** Construtor exigido pelo JPA. */
    protected Document() {
    }

    /** Cadastra um documento de procedimento. */
    public Document(String title, String content, Long createdBy) {
        this.title = title;
        this.content = content;
        this.createdBy = createdBy;
    }

    /** Identificador. */
    public Long getId() { return id; }

    /** Título. */
    public String getTitle() { return title; }

    /** Conteúdo em texto. */
    public String getContent() { return content; }
}
