package com.itassistant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DocumentRequest(
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 10000) String content) {
}
