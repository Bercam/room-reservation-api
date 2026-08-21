package com.example.demo.model;

import com.example.demo.dto.ReservaRequestDto;
import com.example.demo.enums.StatusReserva;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "reserva")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.REFRESH,fetch = FetchType.EAGER)
    private Usuario usuario;

    @ManyToOne(cascade = CascadeType.REFRESH,fetch = FetchType.EAGER)
    private Sala sala;

    @ManyToOne
    private Secao secao;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusReserva statusReserva;


    public Reserva(Sala sala, Usuario usuario,Secao secao) {
        this.sala = sala;
        this.usuario = usuario;
        this.secao = secao;
        this.statusReserva = StatusReserva.MARCADA;
    }




}
