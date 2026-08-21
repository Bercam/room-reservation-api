package com.example.demo.validations.usuario.postUsuario;

import com.example.demo.exception.ValidacaoPostUsuarioException;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRespository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EmailDoUsuarioValidations implements ValidacaoPostUsuario{
    private final UsuarioRespository respository;

    @Override
    public void validar(Usuario usuario) {
        if(respository.existsByEmail(usuario.getEmail())){
            throw new ValidacaoPostUsuarioException("o email: "+usuario.getEmail()+ " já cadastrado");
        }
    }


}
