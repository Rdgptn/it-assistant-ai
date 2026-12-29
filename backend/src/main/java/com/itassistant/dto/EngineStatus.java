package com.itassistant.dto;

import com.itassistant.ai.router.AiEngine;

public record EngineStatus(AiEngine engine, String description, boolean available) {
}
