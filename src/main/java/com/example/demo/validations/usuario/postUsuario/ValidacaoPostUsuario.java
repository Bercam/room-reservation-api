package com.example.demo.validations.usuario.postUsuario;

import com.example.demo.dto.UsuarioRequestDto;
import com.example.demo.model.Usuario;

public interface ValidacaoPostUsuario {
    void validar(Usuario usuario);
}
