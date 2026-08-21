package com.example.demo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.time.Duration;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HorarioIntervalo {

    @NotNull
    private LocalTime inicio;

    @NotNull
    private LocalTime fim;

    public boolean conflitaCom(HorarioIntervalo outro) {
        return ! (this.fim.isBefore(outro.inicio) || this.inicio.isAfter(outro.fim));
    }

    public Duration getDuracao() {
        return Duration.between(inicio, fim);
    }
}
