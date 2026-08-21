package com.example.demo.dto;

import com.example.demo.enums.StatusSala;
import jakarta.validation.constraints.NotNull;

public record SalaResponseDto(
        @NotNull(message = "O id da sala não pode ser nulo")
        Long id,
        @NotNull(message = "O status da sala não pode ser nulo")
        StatusSala status
) {
}
