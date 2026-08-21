package com.example.demo.validations.reserva.postReserva;

import com.example.demo.exception.ValidacaoPostReservaException;
import com.example.demo.model.Reserva;

public class SalaDaReservaNaoNulaValidation implements ValidacaoPostReserva{

    @Override
    public void validar(Reserva reserva) {
        if(reserva.getSala() == null){
            throw new ValidacaoPostReservaException("Sala da reserva: "+reserva.getId()+" não pode ser nula");
        }
    }
}
