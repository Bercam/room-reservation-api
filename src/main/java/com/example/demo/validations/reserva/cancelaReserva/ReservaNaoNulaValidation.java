package com.example.demo.validations.reserva.cancelaReserva;

import com.example.demo.model.Reserva;

public class ReservaNaoNulaValidation implements ValidacaoCancelaReserva{
    @Override
    public void validar(Reserva reserva) {
        if(reserva == null){
            throw new IllegalArgumentException("Reserva não pode ser nula");
        }
    }
}
