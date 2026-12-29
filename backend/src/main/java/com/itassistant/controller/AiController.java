package com.itassistant.controller;

import com.itassistant.ai.router.AiRouter;
import com.itassistant.dto.*;
import com.itassistant.security.CurrentUser;
import com.itassistant.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final ChatService chat;
    private final AiRouter router;

    /** Recebe o serviço de chat e o seletor de IA. */
    public AiController(ChatService chat, AiRouter router) {
        this.chat = chat;
        this.router = router;
    }

    /** Envia uma pergunta à IA. */
    @PostMapping("/chat")
    public ChatResponse chat(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ChatRequest request) {
        return chat.ask(CurrentUser.id(jwt), request);
    }

    /** Lista as conversas do usuário. */
    @GetMapping("/history")
    public List<ConversationResponse> history(@AuthenticationPrincipal Jwt jwt) {
        return chat.history(CurrentUser.id(jwt));
    }

    /** Mostra as mensagens de uma conversa. */
    @GetMapping("/history/{id}")
    public List<MessageResponse> messages(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return chat.messagesOf(id, CurrentUser.id(jwt));
    }

    /** Informa quais mecanismos estão disponíveis. */
    @GetMapping("/engines")
    public List<EngineStatus> engines() {
        return router.status();
    }
}
