package com.example.demo.dto;

import com.example.demo.enums.StatusReserva;
import com.example.demo.enums.StatusSala;
import jakarta.validation.constraints.NotNull;

public record SalaGetResponseDto(
        @NotNull(message = "O id da sala não pode ser nulo")
        Long sala_id,
        @NotNull(message = "O status da reserva não pode ser nulo")
        StatusSala statusReserva,
        @NotNull(message = "A capacidade da Sala não pode ser nulo")
        Integer capacidade,
        @NotNull(message = "A quantidade de reservas não pode ser nulo")
        Integer quantidadeReservas
) {
}
