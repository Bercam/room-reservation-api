package com.example.demo.validations.sala.postSala;

import com.example.demo.exception.ValidacaoPostSalaException;
import com.example.demo.model.Sala;

public class CapacidadeSalaValidation implements  ValidacaoPostSala{
    @Override
    public void validar(Sala sala) {
        if(sala.getCapaciadade()<=0){
            throw new ValidacaoPostSalaException("Sala id:"+sala.getId()+" esta com capacidade 0 ou inferior");
        }
    }
}
