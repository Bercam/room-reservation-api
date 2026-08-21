package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "secao")
public class Secao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Sala sala;

    @OneToMany(mappedBy = "secao", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reserva> reservas;


    @Embedded
    @CollectionTable(name = "secao_horarios", joinColumns = @JoinColumn(name = "secao_id"))
    private HorarioIntervalo horarioIntervalo;

    public int getTotalReservas(){
        return reservas.size();
    }

}
