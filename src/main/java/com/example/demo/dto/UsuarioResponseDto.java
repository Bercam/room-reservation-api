package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public record UsuarioResponseDto(
        @NotNull(message = "O id do usuario não pode ser nulo")
        Long id
) {
}
