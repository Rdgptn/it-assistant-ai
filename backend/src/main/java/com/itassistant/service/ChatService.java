package com.itassistant.service;

import com.itassistant.ai.router.AiRouter;
import com.itassistant.dto.ChatRequest;
import com.itassistant.dto.ChatResponse;
import com.itassistant.dto.ConversationResponse;
import com.itassistant.dto.MessageResponse;
import com.itassistant.model.Conversation;
import com.itassistant.model.Message;
import com.itassistant.model.Sender;
import com.itassistant.repository.ConversationRepository;
import com.itassistant.repository.MessageRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/** Conduz a conversa: histórico, consulta a documentos, IA e gravação. */
@Service
public class ChatService {

    private final AiRouter router;
    private final PromptBuilder prompts;
    private final KnowledgeService knowledge;
    private final ConversationRepository conversations;
    private final MessageRepository messages;

    /** Recebe os componentes usados no chat. */
    public ChatService(AiRouter router, PromptBuilder prompts, KnowledgeService knowledge,
                       ConversationRepository conversations, MessageRepository messages) {
        this.router = router;
        this.prompts = prompts;
        this.knowledge = knowledge;
        this.conversations = conversations;
        this.messages = messages;
    }

    /** Responde uma pergunta. Só grava a conversa se a IA responder. */
    public ChatResponse ask(Long userId, ChatRequest request) {
        Conversation conversation = null;
        List<Message> history = List.of();
        if (request.conversationId() != null) {
            conversation = find(request.conversationId(), userId);
            if (conversation.getEngine() != request.engine()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "Para trocar de mecanismo, inicie uma nova conversa.");
            }
            history = messages.findByConversationIdOrderById(conversation.getId());
        }

        List<KnowledgeService.Snippet> snippets = request.useKnowledgeBase()
                ? knowledge.search(request.message())
                : List.of();
        String raw = router.generate(request.engine(), prompts.build(history, snippets, request.message()));
        boolean suggestTicket = raw.contains(PromptBuilder.TICKET_MARKER);
        String answer = raw.replace(PromptBuilder.TICKET_MARKER, "").strip();

        if (conversation == null) {
            conversation = conversations.save(
                    new Conversation(userId, title(request.message()), request.engine()));
        }
        messages.save(new Message(conversation.getId(), Sender.USUARIO, request.message()));
        messages.save(new Message(conversation.getId(), Sender.ASSISTENTE, answer));

        List<String> sources = snippets.stream().map(KnowledgeService.Snippet::title).distinct().toList();
        return new ChatResponse(conversation.getId(), answer, sources, suggestTicket);
    }

    /** Lista as conversas do usuário. */
    public List<ConversationResponse> history(Long userId) {
        return conversations.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(ConversationResponse::from)
                .toList();
    }

    /** Devolve as mensagens de uma conversa do próprio usuário. */
    public List<MessageResponse> messagesOf(Long conversationId, Long userId) {
        find(conversationId, userId);
        return messages.findByConversationIdOrderById(conversationId).stream()
                .map(MessageResponse::from)
                .toList();
    }

    /** Impede o acesso a conversas de outras pessoas. */
    private Conversation find(Long id, Long userId) {
        return conversations.findByIdAndUserId(id, userId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conversa não encontrada."));
    }

    /** Usa o começo da primeira pergunta como título. */
    private String title(String message) {
        String text = message.strip().replaceAll("\\s+", " ");
        return text.length() <= 60 ? text : text.substring(0, 57) + "...";
    }
}
