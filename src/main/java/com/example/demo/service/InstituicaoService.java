package com.example.demo.service;

import com.example.demo.dto.InstituicaoRequestDto;
import com.example.demo.dto.InstituicaoResponseDto;
import com.example.demo.mapper.InstituicaoMapper;
import com.example.demo.model.Instituicao;
import com.example.demo.repository.InstituicaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InstituicaoService {

    private final InstituicaoRepository instituicaoRepository;

    public InstituicaoResponseDto postInstituicao(InstituicaoRequestDto dto) {
        Instituicao instituicao = new Instituicao(dto);

        instituicaoRepository.save(instituicao);

        return InstituicaoMapper.toResponseDto(instituicao);
    }
}
