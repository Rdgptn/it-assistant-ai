package com.itassistant.service;

import com.itassistant.dto.LoginRequest;
import com.itassistant.dto.LoginResponse;
import com.itassistant.dto.RegisterRequest;
import com.itassistant.model.Role;
import com.itassistant.model.User;
import com.itassistant.repository.UserRepository;
import com.itassistant.security.TokenService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/** Autenticação por e-mail e senha. */
@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final TokenService tokens;

    /** Recebe o repositório, o verificador de senha e o emissor de token. */
    public AuthService(UserRepository users, PasswordEncoder encoder, TokenService tokens) {
        this.users = users;
        this.encoder = encoder;
        this.tokens = tokens;
    }

    /** Confere as credenciais e devolve o token. */
    public LoginResponse login(LoginRequest request) {
        User user = users.findByEmailIgnoreCase(request.email().trim())
                .filter(u -> encoder.matches(request.password(), u.getPasswordHash()))
                // A mesma mensagem não revela se o e-mail existe.
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                        "E-mail ou senha inválidos."));
        return new LoginResponse(tokens.generate(user), user.getName(), user.getRole(), user.getDepartment());
    }

    /** Registra um funcionário comum; o perfil administrativo nunca é escolhido no formulário. */
    public LoginResponse register(RegisterRequest request) {
        String email = request.email().trim();
        if (users.findByEmailIgnoreCase(email).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe uma conta com este e-mail.");
        }
        User user = users.save(new User(
                request.name().strip(), email, encoder.encode(request.password()),
                Role.FUNCIONARIO, request.department().strip()));
        return new LoginResponse(tokens.generate(user), user.getName(), user.getRole(), user.getDepartment());
    }
}
