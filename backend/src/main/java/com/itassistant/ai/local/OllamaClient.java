package com.itassistant.ai.local;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itassistant.ai.AiClient;
import com.itassistant.ai.router.AiEngine;
import com.itassistant.config.AiProperties;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

/** IA executada no próprio computador pelo Ollama. */
@Component
public class OllamaClient implements AiClient {

    private final AiProperties.Ollama config;
    private final ObjectMapper mapper;
    private final ChatModel model;
    private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();

    /** Monta o modelo LangChain4j a partir da configuração. */
    public OllamaClient(AiProperties properties, ObjectMapper mapper) {
        this.config = properties.ollama();
        this.mapper = mapper;
        this.model = OllamaChatModel.builder()
                .baseUrl(config.baseUrl())
                .modelName(config.model())
                .temperature(0.2)
                // Computadores modestos demoram a responder.
                .timeout(Duration.ofMinutes(3))
                .maxRetries(0)
                .build();
    }

    /** Identifica o mecanismo. */
    @Override
    public AiEngine engine() {
        return AiEngine.LOCAL;
    }

    /** Nome exibido na tela de chat. */
    @Override
    public String description() {
        return "Ollama (" + config.model() + ")";
    }

    /** Verifica se o Ollama está ligado e se o modelo foi baixado. */
    @Override
    public boolean isAvailable() {
        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(config.baseUrl() + "/api/tags"))
                    .timeout(Duration.ofSeconds(3))
                    .build();
            String body = http.send(request, HttpResponse.BodyHandlers.ofString()).body();
            for (JsonNode item : mapper.readTree(body).path("models")) {
                String name = item.path("name").asText();
                if (name.equals(config.model()) || name.equals(config.model() + ":latest")) {
                    return true;
                }
            }
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /** Envia a conversa ao modelo local. */
    @Override
    public String generate(List<ChatMessage> messages) {
        return model.chat(messages).aiMessage().text();
    }
}
