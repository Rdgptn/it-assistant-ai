package com.itassistant.controller;

import com.itassistant.dto.DashboardResponse;
import com.itassistant.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/dashboard")
public class DashboardController {

    private final DashboardService service;

    /** Recebe o serviço de indicadores. */
    public DashboardController(DashboardService service) {
        this.service = service;
    }

    /** Indicadores do painel (somente administrador). */
    @GetMapping
    public DashboardResponse summary() {
        return service.summary();
    }
}
