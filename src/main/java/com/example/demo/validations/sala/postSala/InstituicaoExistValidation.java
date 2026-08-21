package com.example.demo.validations.sala.postSala;

import com.example.demo.model.Sala;

public class InstituicaoExistValidation implements ValidacaoPostSala {

    @Override
    public void validar(Sala sala) {
        if(sala.getInstituicao()==null){
            throw new RuntimeException("Sala id:"+sala.getId()+" esta sem instituicao");
        }
    }
}
