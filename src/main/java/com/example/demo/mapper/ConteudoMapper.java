package com.example.demo.mapper;

import com.example.demo.dto.ConteudoResponseDto;
import com.example.demo.model.Conteudo;
import org.springframework.http.ResponseEntity;

public class ConteudoMapper {

    public static ConteudoResponseDto toDtoResponse(Conteudo conteudo) {
        return new ConteudoResponseDto(conteudo.getId());
    }
}
