package com.itassistant.repository;

import com.itassistant.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    /** Conversas de um usuário, da mais nova para a mais antiga. */
    List<Conversation> findByUserIdOrderByCreatedAtDesc(Long userId);

    /** Busca uma conversa somente se pertencer ao usuário. */
    Optional<Conversation> findByIdAndUserId(Long id, Long userId);
}
