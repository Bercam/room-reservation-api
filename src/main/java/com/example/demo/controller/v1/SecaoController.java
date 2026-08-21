package com.example.demo.controller.v1;

import com.example.demo.dto.SecaoRequestDto;
import com.example.demo.dto.SecaoResponseDto;
import com.example.demo.model.Secao;
import com.example.demo.service.SecaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secao")
@RequiredArgsConstructor
public class SecaoController {

    private final SecaoService secaoService;

    @PostMapping
    ResponseEntity<SecaoResponseDto> postSecao(SecaoRequestDto dto){



    }
}
