package com.example.demo.dto;

import com.example.demo.enums.StatusReserva;
import com.example.demo.model.HorarioIntervalo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record ReservaResponseDto(
        @NotNull(message = "O id da reserva não pode ser nulo")
        Long sala_id,
        @NotNull(message = "O Status da reserva não pode ser nulo")
        StatusReserva statusReserva,
        @Valid
        HorarioIntervalo horario
) {
}
