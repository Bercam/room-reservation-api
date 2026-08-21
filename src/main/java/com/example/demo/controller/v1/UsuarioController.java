package com.example.demo.controller.v1;

import com.example.demo.dto.UsuarioRequestDto;
import com.example.demo.dto.UsuarioResponseDto;
import com.example.demo.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/usuario")
@RestController
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    ResponseEntity<UsuarioResponseDto> postUsuario(@Valid @RequestBody UsuarioRequestDto dto){
        UsuarioResponseDto responseDto = usuarioService.postUsuario(dto);
        return ResponseEntity.ok(responseDto);
    }
}
