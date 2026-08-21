package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequestDto(
        @NotBlank(message = "O nome do usuario nao pode ser nulo")
        String nome,
        @Email(message = "o email do usuario nao pode ser nulo")
        String email
){ }
