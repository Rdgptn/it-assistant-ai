package com.itassistant.repository;

import com.itassistant.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    /** Todos os chamados, do mais recente para o mais antigo. */
    List<Ticket> findAllByOrderByUpdatedAtDesc();

    /** Chamados de um funcionário. */
    List<Ticket> findByRequesterIdOrderByUpdatedAtDesc(Long requesterId);
}
