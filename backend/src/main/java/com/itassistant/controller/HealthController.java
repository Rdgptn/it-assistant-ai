package com.itassistant.controller;

import com.itassistant.dto.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Permite ao frontend saber se o backend está no ar. */
@RestController
@RequestMapping("/api/health")
public class HealthController {

    /** Responde que o servidor está ativo. */
    @GetMapping
    public HealthResponse health() {
        return new HealthResponse("UP", "IT ASSISTANT AI");
    }
}
