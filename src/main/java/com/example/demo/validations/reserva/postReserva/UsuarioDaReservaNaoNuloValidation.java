package com.example.demo.validations.reserva.postReserva;

import com.example.demo.exception.ValidacaoPostReservaException;
import com.example.demo.model.Reserva;

public class UsuarioDaReservaNaoNuloValidation implements ValidacaoPostReserva{

    @Override
    public void validar(Reserva reserva) {
        if(reserva.getUsuario() == null){
            throw new ValidacaoPostReservaException("Usuario da reserva: "+reserva.getId()+" não pode ser nulo");
        }
    }
}
