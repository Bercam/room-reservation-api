package com.example.demo.controller.v1;

import com.example.demo.dto.ConteudoRequestDto;
import com.example.demo.dto.ConteudoResponseDto;
import com.example.demo.service.ConteudoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/conteudo")
@RequiredArgsConstructor
public class ConteudoController {

    private final ConteudoService conteudoService;


    @PostMapping
    ResponseEntity<ConteudoResponseDto> postConteudo(@Valid @RequestBody ConteudoRequestDto dto){

        ConteudoResponseDto response = conteudoService.postConteudo(dto);

        return ResponseEntity.ok(response);
    }
}
