package com.itassistant.dto;

import java.util.List;

public record DashboardResponse(long total, long open, long inProgress, long resolved,
                                List<CategoryCount> categories, List<TicketResponse> recent) {
}
