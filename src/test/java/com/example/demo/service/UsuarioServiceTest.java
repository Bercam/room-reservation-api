package com.example.demo.service;

import com.example.demo.dto.UsuarioRequestDto;
import com.example.demo.dto.UsuarioResponseDto;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRespository;
import com.example.demo.validations.usuario.postUsuario.ValidacaoPostUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRespository repository;

    @Mock
    private ValidacaoPostUsuario validator;

    private UsuarioService usuarioService;
    private UsuarioRequestDto requestDto;
    private Usuario usuarioSalvo;

    @BeforeEach
    void setUp() {
        usuarioService = new UsuarioService(repository, List.of(validator));

        requestDto = new UsuarioRequestDto("João Silva", "joao@email.com");

        usuarioSalvo = new Usuario("João Silva");
        usuarioSalvo.setId(1L);
        usuarioSalvo.setEmail("joao@email.com");
    }

    @Test
    @DisplayName("Deve criar usuário com sucesso")
    void deveCriarUsuarioComSucesso() {
        when(repository.save(any(Usuario.class))).thenReturn(usuarioSalvo);

        UsuarioResponseDto response = usuarioService.postUsuario(requestDto);

        assertNotNull(response);
        assertEquals(1L, response.id());
        verify(validator).validar(any(Usuario.class));
        verify(repository).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve propagar exceção da validação")
    void devePropagarExcecaoDaValidacao() {
        doThrow(new RuntimeException("Usuário inválido"))
                .when(validator)
                .validar(any(Usuario.class));

        assertThrows(
                RuntimeException.class,
                () -> usuarioService.postUsuario(requestDto)
        );

        verify(repository, never()).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve propagar exceção do repositório")
    void devePropagarExcecaoDoRepositorio() {
        when(repository.save(any(Usuario.class)))
                .thenThrow(new RuntimeException("Erro ao salvar"));

        assertThrows(
                RuntimeException.class,
                () -> usuarioService.postUsuario(requestDto)
        );

        verify(validator).validar(any(Usuario.class));
        verify(repository).save(any(Usuario.class));
    }
}
