package com.itassistant.controller;

import com.itassistant.dto.TicketRequest;
import com.itassistant.dto.TicketResponse;
import com.itassistant.dto.TicketStatusRequest;
import com.itassistant.security.CurrentUser;
import com.itassistant.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService service;

    /** Recebe o serviço de chamados. */
    public TicketController(TicketService service) {
        this.service = service;
    }

    /** Abre um chamado. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody TicketRequest request) {
        return service.create(CurrentUser.id(jwt), request);
    }

    /** Lista os chamados visíveis para o usuário. */
    @GetMapping
    public List<TicketResponse> list(@AuthenticationPrincipal Jwt jwt) {
        return service.list(CurrentUser.id(jwt), CurrentUser.isAdmin(jwt));
    }

    /** Atualiza o status (somente administrador). */
    @PutMapping("/{id}")
    public TicketResponse update(@PathVariable Long id, @Valid @RequestBody TicketStatusRequest request) {
        return service.updateStatus(id, request.status());
    }
}
