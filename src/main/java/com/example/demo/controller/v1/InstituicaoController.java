package com.example.demo.controller.v1;

import com.example.demo.dto.InstituicaoRequestDto;
import com.example.demo.dto.InstituicaoResponseDto;
import com.example.demo.model.Instituicao;
import com.example.demo.service.InstituicaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/instituicao")
@RequiredArgsConstructor
public class InstituicaoController {

    private final InstituicaoService instituicaoService;

    @PostMapping
    ResponseEntity<InstituicaoResponseDto> postInstituicao(@Valid@RequestBody InstituicaoRequestDto dto){
        InstituicaoResponseDto response = instituicaoService.postInstituicao(dto);
        return ResponseEntity.ok(response);
    }
}
