package com.itassistant.service;

import com.itassistant.dto.CategoryCount;
import com.itassistant.dto.DashboardResponse;
import com.itassistant.dto.TicketResponse;
import com.itassistant.model.Ticket;
import com.itassistant.model.TicketStatus;
import com.itassistant.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Calcula os indicadores a partir dos chamados gravados. */
@Service
public class DashboardService {

    private final TicketRepository tickets;

    /** Recebe o repositório de chamados. */
    public DashboardService(TicketRepository tickets) {
        this.tickets = tickets;
    }

    /** Totais por status, categorias mais frequentes e atividades recentes. */
    public DashboardResponse summary() {
        List<Ticket> all = tickets.findAllByOrderByUpdatedAtDesc();
        Map<String, Long> byCategory = all.stream()
                .collect(Collectors.groupingBy(t -> t.getCategory().getName(), Collectors.counting()));
        List<CategoryCount> categories = byCategory.entrySet().stream()
                .map(e -> new CategoryCount(e.getKey(), e.getValue()))
                .sorted(Comparator.comparingLong(CategoryCount::total).reversed())
                .toList();
        return new DashboardResponse(
                all.size(),
                count(all, TicketStatus.ABERTO),
                count(all, TicketStatus.EM_ANDAMENTO),
                count(all, TicketStatus.RESOLVIDO),
                categories,
                all.stream().limit(5).map(TicketResponse::from).toList());
    }

    /** Conta os chamados em um status. */
    private long count(List<Ticket> all, TicketStatus status) {
        return all.stream().filter(t -> t.getStatus() == status).count();
    }
}
