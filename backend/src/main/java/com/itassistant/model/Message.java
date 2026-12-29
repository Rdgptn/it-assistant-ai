package com.itassistant.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "mensagens")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "conversa_id", nullable = false)
    private Long conversationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "remetente", nullable = false)
    private Sender sender;

    @Column(name = "conteudo", nullable = false, columnDefinition = "text")
    private String content;

    @Column(name = "criado_em", nullable = false)
    private Instant createdAt = Instant.now();

    /** Construtor exigido pelo JPA. */
    protected Message() {
    }

    /** Cria uma mensagem de uma conversa. */
    public Message(Long conversationId, Sender sender, String content) {
        this.conversationId = conversationId;
        this.sender = sender;
        this.content = content;
    }

    /** Quem escreveu. */
    public Sender getSender() { return sender; }

    /** Texto da mensagem. */
    public String getContent() { return content; }
}
