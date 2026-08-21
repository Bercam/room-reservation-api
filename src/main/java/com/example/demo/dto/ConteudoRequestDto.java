package com.example.demo.dto;

import com.example.demo.enums.Disponibilidade;
import com.example.demo.enums.StatusConteudo;
import com.example.demo.enums.TipoConteudo;
import com.example.demo.model.HorarioIntervalo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ConteudoRequestDto(
        @NotBlank(message = "nome de conteudo nao pode ser blanck")
        @NotNull(message = "nome de conteudo nao pode ser nulo")
        String nome,
        @NotNull(message = "horarioIntervalo de conteudo nao pode ser nulo")
        HorarioIntervalo horarioIntervalo,
        @NotNull(message = "tipoConteudo de conteudo nao pode ser nulo")
        TipoConteudo tipoConteudo,
        @NotNull(message = "disponibilidade de conteudo nao pode ser nulo")
        Disponibilidade disponibilidade,
        @NotNull(message = "statusConteudo de conteudo nao pode ser nulo")
        StatusConteudo statusConteudo
) {
}
