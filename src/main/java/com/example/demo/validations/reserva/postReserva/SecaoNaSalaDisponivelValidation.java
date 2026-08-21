package com.example.demo.validations.reserva.postReserva;

import com.example.demo.exception.ValidacaoPostReservaException;
import com.example.demo.model.Reserva;
import com.example.demo.validations.sala.postSala.ValidacaoPostSala;

public class SecaoNaSalaDisponivelValidation implements ValidacaoPostReserva {
    @Override
    public void validar(Reserva reserva) {
        if(reserva.getSala().getCapaciadade()<=reserva.getSecao().getTotalReservas()){
            throw new ValidacaoPostReservaException(" Capacidade da sala para essa secao atingiu o limite.");
        }
    }
}
