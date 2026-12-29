package com.itassistant.dto;

import com.itassistant.model.Ticket;
import com.itassistant.model.TicketStatus;

import java.time.Instant;

public record TicketResponse(Long id, String title, String description, String category,
                             TicketStatus status, String requester, Instant createdAt, Instant updatedAt) {

    /** Converte a entidade em resposta, sem expor dados sensíveis do usuário. */
    public static TicketResponse from(Ticket t) {
        return new TicketResponse(t.getId(), t.getTitle(), t.getDescription(), t.getCategory().getName(),
                t.getStatus(), t.getRequester().getName(), t.getCreatedAt(), t.getUpdatedAt());
    }
}
