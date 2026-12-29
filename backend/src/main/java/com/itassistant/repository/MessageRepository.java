package com.itassistant.repository;

import com.itassistant.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    /** Mensagens de uma conversa em ordem de envio. */
    List<Message> findByConversationIdOrderById(Long conversationId);
}
