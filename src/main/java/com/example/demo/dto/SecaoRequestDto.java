package com.example.demo.dto;

import com.example.demo.model.HorarioIntervalo;
import jakarta.validation.constraints.NotNull;

public record SecaoRequestDto(
        @NotNull(message = "O id da secao não pode ser nulo")
        Long sala_id,
        @NotNull(message = "O horarioIntervalo da secao não pode ser nulo")
        HorarioIntervalo horarioIntervalo
) {
}
