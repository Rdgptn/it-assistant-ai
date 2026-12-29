package com.itassistant.ai.router;

/** O mecanismo escolhido não pode atender a pergunta. */
public class EngineUnavailableException extends RuntimeException {

    /** Cria o erro com a mensagem que será mostrada ao usuário. */
    public EngineUnavailableException(String message) {
        super(message);
    }
}
