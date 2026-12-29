package com.itassistant.ai;

import com.itassistant.ai.router.AiEngine;
import dev.langchain4j.data.message.ChatMessage;

import java.util.List;

/** Contrato comum entre a IA local e a IA em nuvem. */
public interface AiClient {

    /** Qual mecanismo esta implementação representa. */
    AiEngine engine();

    /** Nome do modelo ou do provedor, para exibição. */
    String description();

    /** Indica se o mecanismo pode ser usado agora. */
    boolean isAvailable();

    /** Gera a resposta para a conversa informada. */
    String generate(List<ChatMessage> messages);
}
