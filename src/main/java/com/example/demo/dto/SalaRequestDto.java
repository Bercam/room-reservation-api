package com.example.demo.dto;

import com.example.demo.enums.StatusSala;
import jakarta.validation.constraints.NotNull;

public record SalaRequestDto(
        @NotNull(message = "A capacidade da Sala não pode ser nulo")
        Integer capacidade,
        @NotNull(message = "O id da instituicao não pode ser nulo")
        Long instituicao_id
) {
}
