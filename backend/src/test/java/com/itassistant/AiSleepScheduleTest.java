package com.itassistant;

import com.itassistant.service.AiSleepSchedule;
import org.junit.jupiter.api.Test;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AiSleepScheduleTest {

    private static final ZoneId ZONE = ZoneId.of("America/Sao_Paulo");

    @Test
    void respeitaInicioFimEFimDeSemana() {
        assertFalse(sleeping(2026, 12, 25, 23, 58)); // sexta, antes de 23:59
        assertTrue(sleeping(2026, 12, 25, 23, 59));  // sexta, início
        assertTrue(sleeping(2026, 12, 26, 12, 0));   // sábado
        assertTrue(sleeping(2026, 12, 27, 12, 0));   // domingo
        assertTrue(sleeping(2026, 12, 28, 4, 59));   // segunda, antes das 05:00
        assertFalse(sleeping(2026, 12, 28, 5, 0));   // segunda, retorno
        assertFalse(sleeping(2026, 12, 29, 12, 0));  // terça
    }

    private boolean sleeping(int year, int month, int day, int hour, int minute) {
        return AiSleepSchedule.isWithinRestWindow(
                ZonedDateTime.of(year, month, day, hour, minute, 0, 0, ZONE));
    }
}
