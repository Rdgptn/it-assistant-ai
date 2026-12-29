package com.itassistant.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/** Configurações dos mecanismos de IA (prefixo "ai" do application.yml). */
@ConfigurationProperties("ai")
public record AiProperties(Ollama ollama, Cloud cloud) {

    public record Ollama(String baseUrl, String model) {
    }

    public record Cloud(String provider, String apiKey, String model) {
    }
}
