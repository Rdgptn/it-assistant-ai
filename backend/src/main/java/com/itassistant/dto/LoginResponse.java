package com.itassistant.dto;

import com.itassistant.model.Role;

public record LoginResponse(String token, String name, Role role, String department) {
}
