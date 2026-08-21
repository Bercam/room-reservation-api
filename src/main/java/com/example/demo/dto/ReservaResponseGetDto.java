package com.example.demo.dto;

import com.example.demo.model.HorarioIntervalo;
import jakarta.validation.constraints.NotNull;

public record ReservaResponseGetDto(
        @NotNull(message = "O id da reserva não pode ser nulo")
        Long id,
        HorarioIntervalo horarioIntervalo
) {
}
