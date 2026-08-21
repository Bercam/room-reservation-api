package com.example.demo.validations.reserva.postReserva;

import com.example.demo.exception.ValidacaoPostReservaException;
import com.example.demo.model.Reserva;

public class SecaoNaoNulaValidation implements ValidacaoPostReserva{

    @Override
    public void validar(Reserva reserva) {
        if(reserva.getSecao()==null){
            throw new ValidacaoPostReservaException("Seçao da Reserva: "+reserva.getId()+" nao existe");
        }
    }
}
