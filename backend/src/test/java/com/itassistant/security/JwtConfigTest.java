package com.itassistant.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JwtConfigTest {

    @Test
    void geraChaveTemporariaQuandoSegredoEstaVazio() {
        assertDoesNotThrow(() -> new JwtConfig(""));
    }

    @Test
    void rejeitaSegredoConfiguradoMuitoCurto() {
        assertThrows(IllegalStateException.class, () -> new JwtConfig("curto"));
    }

    @Test
    void aceitaSegredoConfiguradoComPeloMenosTrintaEDoisCaracteres() {
        assertDoesNotThrow(() -> new JwtConfig("x".repeat(32)));
    }
}
