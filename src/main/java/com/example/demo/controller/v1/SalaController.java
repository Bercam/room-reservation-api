package com.example.demo.controller.v1;

import com.example.demo.dto.SalaGetResponseDto;
import com.example.demo.dto.SalaRequestDto;
import com.example.demo.dto.SalaResponseDto;
import com.example.demo.service.SalaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/sala")
@RestController
@RequiredArgsConstructor
public class SalaController {
    private final SalaService service;

    @PostMapping
    public ResponseEntity<SalaResponseDto> postSala(@Valid @RequestBody SalaRequestDto dto) {
        SalaResponseDto responseDto = service.postSala(dto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaGetResponseDto> getSala(@PathVariable("id") Long id) {
        SalaGetResponseDto responseDto = service.getSala(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<Page<SalaGetResponseDto>> getSalas(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        Page<SalaGetResponseDto> responseDtos = service.getSalas(pageable);
        return ResponseEntity.ok(responseDtos);
    }
}
