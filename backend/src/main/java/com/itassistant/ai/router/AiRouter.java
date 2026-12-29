package com.itassistant.ai.router;

import com.itassistant.ai.AiClient;
import com.itassistant.dto.EngineStatus;
import com.itassistant.service.AiSleepSchedule;
import dev.langchain4j.data.message.ChatMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Encaminha a pergunta ao mecanismo escolhido pelo usuário.
 * Nunca troca de mecanismo sozinho, para não enviar dados à nuvem sem consentimento.
 */
@Service
public class AiRouter {

    private static final Logger log = LoggerFactory.getLogger(AiRouter.class);

    private final List<AiClient> clients;
    private final AiSleepSchedule sleepSchedule;

    /** Recebe todas as implementações de IA registradas. */
    public AiRouter(List<AiClient> clients, AiSleepSchedule sleepSchedule) {
        this.clients = clients;
        this.sleepSchedule = sleepSchedule;
    }

    /** Situação de cada mecanismo, para a tela de chat. */
    public List<EngineStatus> status() {
        boolean sleeping = sleepSchedule.isSleeping();
        return clients.stream()
                .map(c -> new EngineStatus(c.engine(),
                        sleeping ? "Em repouso · retorna segunda-feira às 05:00" : c.description(),
                        !sleeping && c.isAvailable()))
                .toList();
    }

    /** Gera a resposta usando somente o mecanismo pedido. */
    public String generate(AiEngine engine, List<ChatMessage> messages) {
        if (sleepSchedule.isSleeping()) {
            throw new EngineUnavailableException("A IA está em repouso e volta na segunda-feira às 05:00 (horário de São Paulo).");
        }
        AiClient client = clients.stream()
                .filter(c -> c.engine() == engine)
                .findFirst()
                .orElseThrow(() -> new EngineUnavailableException("Mecanismo não configurado."));
        String name = engine == AiEngine.LOCAL ? "A IA local" : "A IA em nuvem";
        if (!client.isAvailable()) {
            throw new EngineUnavailableException(name + " está indisponível. Verifique a configuração.");
        }
        try {
            return client.generate(messages);
        } catch (RuntimeException e) {
            log.warn("Falha no mecanismo {}: {}", engine, e.getMessage());
            throw new EngineUnavailableException(name + " não conseguiu responder agora. Tente novamente.");
        }
    }
}
