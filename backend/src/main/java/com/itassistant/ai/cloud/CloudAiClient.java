package com.itassistant.ai.cloud;

import com.itassistant.ai.AiClient;
import com.itassistant.ai.router.AiEngine;
import com.itassistant.config.AiProperties;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.List;

/** IA em nuvem (Google Gemini ou Groq). */
@Component
public class CloudAiClient implements AiClient {

    private final CloudProvider provider;
    private final String modelName;
    private final ChatModel model;

    /** Sem chave configurada, o mecanismo fica indisponível. */
    public CloudAiClient(AiProperties properties) {
        AiProperties.Cloud config = properties.cloud();
        this.provider = CloudProvider.from(config.provider());
        this.modelName = config.model() == null || config.model().isBlank()
                ? provider.defaultModel()
                : config.model();
        this.model = config.apiKey() == null || config.apiKey().isBlank()
                ? null
                : OpenAiChatModel.builder()
                        .baseUrl(provider.baseUrl())
                        .apiKey(config.apiKey())
                        .modelName(modelName)
                        .timeout(Duration.ofSeconds(60))
                        .maxRetries(0)
                        .build();
    }

    /** Identifica o mecanismo. */
    @Override
    public AiEngine engine() {
        return AiEngine.CLOUD;
    }

    /** Nome exibido na tela de chat. */
    @Override
    public String description() {
        return provider.label() + " (" + modelName + ")";
    }

    /** Disponível quando há chave. Falhas de rede ou cota aparecem no envio. */
    @Override
    public boolean isAvailable() {
        return model != null;
    }

    /** Envia a conversa ao provedor externo. */
    @Override
    public String generate(List<ChatMessage> messages) {
        return model.chat(messages).aiMessage().text();
    }
}
