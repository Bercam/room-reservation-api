package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public record SecaoResponseDto(
        @NotNull(message = "O id do Secao não pode ser nulo")
        Long id
) {
}
