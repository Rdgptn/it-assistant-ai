package com.itassistant.dto;

import com.itassistant.model.Document;

public record DocumentResponse(Long id, String title, String content) {

    /** Converte a entidade em resposta da API. */
    public static DocumentResponse from(Document d) {
        return new DocumentResponse(d.getId(), d.getTitle(), d.getContent());
    }
}
