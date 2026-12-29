package com.itassistant.dto;

import java.util.List;

public record ChatResponse(Long conversationId, String answer, List<String> sources, boolean suggestTicket) {
}
