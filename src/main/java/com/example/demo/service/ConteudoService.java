package com.example.demo.service;

import com.example.demo.dto.ConteudoRequestDto;
import com.example.demo.dto.ConteudoResponseDto;
import com.example.demo.mapper.ConteudoMapper;
import com.example.demo.model.Conteudo;
import com.example.demo.repository.ConteudoRepository;
import com.example.demo.validations.conteudo.ValidacaoConteudoPost;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConteudoService {

    private final ConteudoRepository conteudoRepository;

    private final ValidacaoConteudoPost validacaoConteudoPost;


    public ConteudoResponseDto postConteudo(ConteudoRequestDto dto) {

        Conteudo conteudo = new Conteudo(dto);

         conteudoRepository.save(conteudo);

         return  ConteudoMapper.toDtoResponse(conteudo);
    }
}
