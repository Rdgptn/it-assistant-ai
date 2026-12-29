package com.itassistant.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "chamados")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id")
    private User requester;

    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id")
    private Category category;

    @Column(name = "titulo", nullable = false)
    private String title;

    @Column(name = "descricao", nullable = false, columnDefinition = "text")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketStatus status = TicketStatus.ABERTO;

    @Column(name = "criado_em", nullable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "atualizado_em", nullable = false)
    private Instant updatedAt = Instant.now();

    /** Construtor exigido pelo JPA. */
    protected Ticket() {
    }

    /** Abre um chamado com status "Aberto". */
    public Ticket(User requester, Category category, String title, String description) {
        this.requester = requester;
        this.category = category;
        this.title = title;
        this.description = description;
    }

    /** Altera o status e registra o momento da mudança. */
    public void changeStatus(TicketStatus newStatus) {
        this.status = newStatus;
        this.updatedAt = Instant.now();
    }

    /** Identificador. */
    public Long getId() { return id; }

    /** Quem abriu. */
    public User getRequester() { return requester; }

    /** Categoria. */
    public Category getCategory() { return category; }

    /** Título. */
    public String getTitle() { return title; }

    /** Descrição do problema. */
    public String getDescription() { return description; }

    /** Status atual. */
    public TicketStatus getStatus() { return status; }

    /** Data de abertura. */
    public Instant getCreatedAt() { return createdAt; }

    /** Última alteração. */
    public Instant getUpdatedAt() { return updatedAt; }
}
