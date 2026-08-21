package com.example.demo.model;

import com.example.demo.dto.ConteudoRequestDto;
import com.example.demo.enums.Disponibilidade;
import com.example.demo.enums.StatusConteudo;
import com.example.demo.enums.TipoConteudo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "conteudo")
public class Conteudo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nome;

    @Embedded
    @CollectionTable(name = "conteudo_duracao", joinColumns = @JoinColumn(name = "conteudo_id"))
    private HorarioIntervalo duracao;

    @Enumerated
    private TipoConteudo tipoConteudo;

    @Enumerated
    private Disponibilidade disponibilidade;

    @Enumerated
    private StatusConteudo statusConteudo;

    @OneToMany(mappedBy = "conteudo",fetch = FetchType.LAZY,cascade = CascadeType.REFRESH)
    private List<Sala> sala;

    public Conteudo(ConteudoRequestDto dto) {
        this.nome = dto.nome();
        this.duracao = dto.horarioIntervalo();
        this.tipoConteudo = dto.tipoConteudo();
        this.disponibilidade = dto.disponibilidade();
        this.statusConteudo = dto.statusConteudo();
        this.sala = new ArrayList<>();
    }

    public Duration getDuracao() {
        return duracao.getDuracao();
    }
}
