package com.example.demo.mapper;

import com.example.demo.dto.InstituicaoResponseDto;
import com.example.demo.model.Instituicao;

public class InstituicaoMapper {

    public static InstituicaoResponseDto toResponseDto(Instituicao instituicao) {
        return new InstituicaoResponseDto(instituicao.getId());
    }
}
