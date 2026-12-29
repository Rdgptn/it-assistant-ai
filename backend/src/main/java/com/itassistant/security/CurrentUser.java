package com.itassistant.security;

import com.itassistant.model.Role;
import org.springframework.security.oauth2.jwt.Jwt;

/** Lê os dados do usuário autenticado a partir do token. */
public final class CurrentUser {

    private CurrentUser() {
    }

    /** Id do usuário. */
    public static Long id(Jwt jwt) {
        return Long.valueOf(jwt.getSubject());
    }

    /** Indica se o usuário é administrador. */
    public static boolean isAdmin(Jwt jwt) {
        return Role.ADMIN.name().equals(jwt.getClaimAsString("role"));
    }
}
