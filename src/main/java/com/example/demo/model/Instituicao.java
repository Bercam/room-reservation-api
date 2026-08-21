package com.example.demo.model;

import com.example.demo.dto.InstituicaoRequestDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;
import java.time.LocalTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "instituicao")
public class Instituicao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String endereco;

    private String telefone;

    private String email;
    @Embedded
    @CollectionTable(name = "instituicao_horarios_funcionamento", joinColumns = @JoinColumn(name = "instituicao_id"))
    private HorarioIntervalo horarioDeFuncionamento;

    @OneToMany(mappedBy = "instituicao",fetch = jakarta.persistence.FetchType.LAZY,cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Sala> salas;

    public Instituicao(InstituicaoRequestDto dto) {
        this.nome = dto.nome();
        this.endereco = dto.endereco();
        this.telefone = dto.telefone();
        this.email = dto.email();
        this.horarioDeFuncionamento = dto.horarioIntervalo();
        this.salas = new ArrayList<>();
    }

    public Duration getDuracaoHorarioDeFuncionamento() {
        return horarioDeFuncionamento.getDuracao();
    }
}
