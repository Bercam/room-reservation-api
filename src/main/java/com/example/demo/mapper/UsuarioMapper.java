package com.example.demo.mapper;

import com.example.demo.dto.UsuarioResponseDto;
import com.example.demo.model.Usuario;

public class UsuarioMapper {

    public static UsuarioResponseDto toResponseDto(Usuario usuario) {
        return new UsuarioResponseDto(usuario.getId());
    }
}
