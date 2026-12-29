package com.itassistant.service;

import com.itassistant.dto.TicketRequest;
import com.itassistant.dto.TicketResponse;
import com.itassistant.model.Category;
import com.itassistant.model.Ticket;
import com.itassistant.model.TicketStatus;
import com.itassistant.model.User;
import com.itassistant.repository.CategoryRepository;
import com.itassistant.repository.TicketRepository;
import com.itassistant.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/** Regras de abertura e acompanhamento de chamados. */
@Service
public class TicketService {

    private final TicketRepository tickets;
    private final CategoryRepository categories;
    private final UserRepository users;

    /** Recebe os repositórios necessários. */
    public TicketService(TicketRepository tickets, CategoryRepository categories, UserRepository users) {
        this.tickets = tickets;
        this.categories = categories;
        this.users = users;
    }

    /** Abre um chamado em nome do usuário autenticado. */
    public TicketResponse create(Long userId, TicketRequest request) {
        User user = users.findById(userId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuário não encontrado."));
        Category category = categories.findById(request.categoryId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria inválida."));
        Ticket ticket = new Ticket(user, category, request.title().strip(), request.description().strip());
        return TicketResponse.from(tickets.save(ticket));
    }

    /** O administrador vê todos; o funcionário, apenas os seus. */
    public List<TicketResponse> list(Long userId, boolean admin) {
        List<Ticket> found = admin
                ? tickets.findAllByOrderByUpdatedAtDesc()
                : tickets.findByRequesterIdOrderByUpdatedAtDesc(userId);
        return found.stream().map(TicketResponse::from).toList();
    }

    /** Atualiza o status de um chamado. */
    public TicketResponse updateStatus(Long id, TicketStatus status) {
        Ticket ticket = tickets.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado."));
        ticket.changeStatus(status);
        return TicketResponse.from(tickets.save(ticket));
    }
}
