package com.example.demo.validations.reserva.postReserva;

import com.example.demo.exception.ValidacaoPostSalaException;
import com.example.demo.model.Reserva;

public class SecaoBateComSalaDaReservaValidation implements ValidacaoPostReserva {


    @Override
    public void validar(Reserva reserva) {
        if(!reserva.getSala().getSecoes().contains(reserva.getSecao())){
            throw new ValidacaoPostSalaException("Reserva id:"+reserva.getId()+" que esta na sala: "+reserva.getSala().getId() +" tem secao: "+reserva.getSecao().getId()+" que nao bate com a secao da sala");
        }
    }
}
