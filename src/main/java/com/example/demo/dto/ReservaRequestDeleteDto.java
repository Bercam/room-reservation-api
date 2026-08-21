package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public record ReservaRequestDeleteDto(
        @NotNull(message = "O id da reserva não pode ser nulo")
        Long id
) {
}
