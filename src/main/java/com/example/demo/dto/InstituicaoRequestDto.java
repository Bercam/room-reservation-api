package com.example.demo.dto;

import com.example.demo.model.HorarioIntervalo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InstituicaoRequestDto(
        @NotBlank(message = "nome da instituicao nao pode ser blank")
        @NotNull(message = "nome da instituicao nao pode ser null")
        String nome,
        @NotBlank(message = "endereco da instituicao nao pode ser blank")
        @NotNull(message = "endereco da instituicao nao pode ser null")
        String endereco,
        @NotBlank(message = "telefone da instituicao nao pode ser blank")
        @NotNull(message = "telefone da instituicao nao pode ser null")
        String telefone,
        @NotBlank(message = "email da instituicao nao pode ser blank")
        @NotNull(message = "email da instituicao nao pode ser null")
        String email,
        @NotNull(message = "nome da instituicao nao pode ser null")
        HorarioIntervalo horarioIntervalo
) {
}
