package com.example.demo.validations.reserva.postReserva;

import com.example.demo.exception.ValidacaoPostSalaException;
import com.example.demo.model.Reserva;

public class ReservaDuplicadaValidation implements ValidacaoPostReserva {

    @Override
    public void validar(Reserva reserva) {
        if(reserva.getSala().getReservas().contains(reserva)){
            throw new ValidacaoPostSalaException("Reserva id:"+reserva.getId()+" ja esta na lista de reservas da sala id:"+reserva.getSala().getId());
        }
    }
}
