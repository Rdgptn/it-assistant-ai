package com.itassistant.dto;

import com.itassistant.model.Message;
import com.itassistant.model.Sender;

public record MessageResponse(Sender sender, String content) {

    /** Converte a entidade em resposta da API. */
    public static MessageResponse from(Message m) {
        return new MessageResponse(m.getSender(), m.getContent());
    }
}
