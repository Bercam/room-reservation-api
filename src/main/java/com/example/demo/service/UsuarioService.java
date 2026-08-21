package com.example.demo.service;

import com.example.demo.dto.UsuarioRequestDto;
import com.example.demo.dto.UsuarioResponseDto;
import com.example.demo.mapper.UsuarioMapper;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRespository;
import com.example.demo.validations.usuario.postUsuario.ValidacaoPostUsuario;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRespository respository;

    private final List<ValidacaoPostUsuario> validacaoPostUsuarios;

    @Transactional
    public UsuarioResponseDto postUsuario(UsuarioRequestDto dto){


        Usuario usuario = new Usuario(dto.nome());

       validacaoPostUsuarios.forEach(v-> v.validar(usuario));
        respository.save(usuario);

        return UsuarioMapper.toResponseDto(usuario);
    }
}
