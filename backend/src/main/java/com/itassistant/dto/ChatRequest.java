package com.itassistant.dto;

import com.itassistant.ai.router.AiEngine;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChatRequest(
        @NotBlank @Size(max = 2000) String message,
        @NotNull AiEngine engine,
        Long conversationId,
        boolean useKnowledgeBase) {
}
