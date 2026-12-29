package com.itassistant.controller;

import com.itassistant.dto.LoginRequest;
import com.itassistant.dto.LoginResponse;
import com.itassistant.dto.RegisterRequest;
import com.itassistant.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    /** Recebe o serviço de autenticação. */
    public AuthController(AuthService service) {
        this.service = service;
    }

    /** Faz o login e devolve o token. */
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return service.login(request);
    }

    /** Registra um funcionário no setor informado. */
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public LoginResponse register(@Valid @RequestBody RegisterRequest request) {
        return service.register(request);
    }
}
