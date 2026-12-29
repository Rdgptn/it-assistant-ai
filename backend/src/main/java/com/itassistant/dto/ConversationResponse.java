package com.itassistant.dto;

import com.itassistant.ai.router.AiEngine;
import com.itassistant.model.Conversation;

import java.time.Instant;

public record ConversationResponse(Long id, String title, AiEngine engine, Instant createdAt) {

    /** Converte a entidade em resposta da API. */
    public static ConversationResponse from(Conversation c) {
        return new ConversationResponse(c.getId(), c.getTitle(), c.getEngine(), c.getCreatedAt());
    }
}
