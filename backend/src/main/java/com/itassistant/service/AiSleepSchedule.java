package com.itassistant.service;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/** Controla a janela semanal em que os modelos de IA não recebem solicitações. */
@Component
public class AiSleepSchedule {

    private static final Logger log = LoggerFactory.getLogger(AiSleepSchedule.class);
    private static final LocalTime SLEEP_START = LocalTime.of(23, 59);
    private static final LocalTime WAKE_TIME = LocalTime.of(5, 0);

    private final ZoneId zone;
    private volatile boolean sleeping;

    public AiSleepSchedule(@Value("${ai.schedule.zone:America/Sao_Paulo}") String zone) {
        this.zone = ZoneId.of(zone);
    }

    /** Recalcula o estado ao iniciar, inclusive se o processo reiniciar durante o repouso. */
    @PostConstruct
    public void initialize() {
        sleeping = isWithinRestWindow(ZonedDateTime.now(zone));
    }

    /** A consulta temporal também protege o serviço caso o processo tenha perdido um tick do scheduler. */
    public boolean isSleeping() {
        sleeping = isWithinRestWindow(ZonedDateTime.now(zone));
        return sleeping;
    }

    /** Inicia o repouso toda sexta-feira às 23:59 no fuso configurado. */
    @Scheduled(cron = "${ai.schedule.sleep-cron:0 59 23 * * FRI}", zone = "${ai.schedule.zone:America/Sao_Paulo}")
    public void enterRestMode() {
        sleeping = true;
        log.info("IA entrou em repouso semanal; volta na segunda-feira às 05:00 ({})", zone);
    }

    /** Reativa a IA toda segunda-feira às 05:00 no fuso configurado. */
    @Scheduled(cron = "${ai.schedule.wake-cron:0 0 5 * * MON}", zone = "${ai.schedule.zone:America/Sao_Paulo}")
    public void resume() {
        sleeping = false;
        log.info("IA saiu do repouso semanal ({})", zone);
    }

    /** Regra isolada para permitir testes precisos dos limites da janela. */
    public static boolean isWithinRestWindow(ZonedDateTime now) {
        DayOfWeek day = now.getDayOfWeek();
        LocalTime time = now.toLocalTime();
        return (day == DayOfWeek.FRIDAY && !time.isBefore(SLEEP_START))
                || day == DayOfWeek.SATURDAY
                || day == DayOfWeek.SUNDAY
                || (day == DayOfWeek.MONDAY && time.isBefore(WAKE_TIME));
    }
}
