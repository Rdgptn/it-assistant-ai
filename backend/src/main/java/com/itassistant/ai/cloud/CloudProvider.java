package com.itassistant.ai.cloud;

/** Provedores aceitos, com endereço e modelo padrão. */
public enum CloudProvider {
    GEMINI("Google Gemini", "https://generativelanguage.googleapis.com/v1beta/openai/", "gemini-3.8-flash"),
    GROQ("Groq", "https://api.groq.com/openai/v1", "openai/gpt-oss-20b");

    private final String label;
    private final String baseUrl;
    private final String defaultModel;

    /** Dados fixos de cada provedor. */
    CloudProvider(String label, String baseUrl, String defaultModel) {
        this.label = label;
        this.baseUrl = baseUrl;
        this.defaultModel = defaultModel;
    }

    /** Converte o texto da configuração; o padrão é Gemini. */
    public static CloudProvider from(String value) {
        return value == null || value.isBlank() ? GEMINI : valueOf(value.trim().toUpperCase());
    }

    /** Nome exibido. */
    public String label() { return label; }

    /** Endereço da API. */
    public String baseUrl() { return baseUrl; }

    /** Modelo usado quando nenhum é informado. */
    public String defaultModel() { return defaultModel; }
}
