package com.example.demo.model;

import com.example.demo.enums.StatusSala;
import com.example.demo.exception.ValidacaoPostSalaException;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "sala")
public class Sala {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer capaciadade;


    @OneToMany(mappedBy = "sala",fetch = FetchType.LAZY,cascade = CascadeType.REFRESH)
    private List<Reserva> reservas;

    @ManyToOne
    private Instituicao instituicao;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusSala statusSala;

    @ManyToOne
    private Conteudo conteudo;

    @OneToMany(mappedBy = "sala",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<Secao> secoes;



    public Sala(Integer capacidade,Instituicao instituicao) {
        this.instituicao = instituicao;
        this.capaciadade=capacidade;
        this.reservas = new ArrayList<>();
        this.setStatusSala(StatusSala.ATIVO);
    }


    public long getMaxSecoes(){
        return this.instituicao.getDuracaoHorarioDeFuncionamento().toMinutes()/ this.conteudo.getDuracao().toMinutes();
    }


    public int getTotalReservas() {
        try {
            return reservas != null ? reservas.size() : 0;
        }catch (NullPointerException ex){
            throw new ValidacaoPostSalaException("A lista de reservas está nula para a sala com ID: " + this.id);
        }
    }


}
