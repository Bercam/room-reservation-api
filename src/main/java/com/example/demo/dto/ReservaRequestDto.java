package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ReservaRequestDto(
        @NotNull(message = "O id da sala não pode ser nulo")
        Long salaId,
        @NotNull(message = "O id da seçao não pode ser nulo")
        Long secaoId,
        @NotNull(message = "O id do usuario não pode ser nulo")
        Long usuarioId
) {
}
