package com.example.demo.service;

import com.example.demo.dto.SalaRequestDto;
import com.example.demo.dto.SalaResponseDto;
import com.example.demo.model.Instituicao;
import com.example.demo.model.Sala;
import com.example.demo.repository.InstituicaoRepository;
import com.example.demo.repository.SalaRepository;
import com.example.demo.validations.sala.postSala.ValidacaoPostSala;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SalaServiceTest {

    @Mock
    private SalaRepository repository;

    @Mock
    private InstituicaoRepository instituicaoRepository;

    @Mock
    private ValidacaoPostSala validator;

    private SalaService salaService;
    private SalaRequestDto requestDto;
    private Instituicao instituicao;
    private Sala salaSalva;

    @BeforeEach
    void setUp() {
        salaService = new SalaService(repository, instituicaoRepository, List.of(validator));

        instituicao = new Instituicao();
        instituicao.setId(1L);
        instituicao.setNome("Universidade Teste");

        requestDto = new SalaRequestDto(30, 1L);

        salaSalva = new Sala(30, instituicao);
        salaSalva.setId(1L);
    }

    @Test
    @DisplayName("Deve criar sala com sucesso")
    void deveCriarSalaComSucesso() {
        when(instituicaoRepository.findById(1L)).thenReturn(Optional.of(instituicao));
        when(repository.save(any(Sala.class))).thenReturn(salaSalva);

        SalaResponseDto response = salaService.postSala(requestDto);

        assertNotNull(response);
        assertEquals(1L, response.id());
        verify(validator).validar(any(Sala.class));
        verify(repository).save(any(Sala.class));
    }

    @Test
    @DisplayName("Deve lançar exceção quando instituição não existir")
    void deveLancarExcecaoQuandoInstituicaoNaoExistir() {
        when(instituicaoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> salaService.postSala(requestDto)
        );

        verify(repository, never()).save(any(Sala.class));
    }

    @Test
    @DisplayName("Deve propagar exceção da validação")
    void devePropagarExcecaoDaValidacao() {
        when(instituicaoRepository.findById(1L)).thenReturn(Optional.of(instituicao));
        doThrow(new RuntimeException("Sala inválida"))
                .when(validator)
                .validar(any(Sala.class));

        assertThrows(
                RuntimeException.class,
                () -> salaService.postSala(requestDto)
        );

        verify(repository, never()).save(any(Sala.class));
    }

    @Test
    @DisplayName("Deve buscar sala por ID com sucesso")
    void deveBuscarSalaPorIdComSucesso() {
        when(repository.findById(1L)).thenReturn(Optional.of(salaSalva));

        var response = salaService.getSala(1L);

        assertNotNull(response);
        assertEquals(1L, response.sala_id());
        assertEquals(30, response.capacidade());

        verify(repository).findById(1L);
    }

    @Test
    @DisplayName("Deve lançar EntityNotFoundException quando sala não existir")
    void deveLancarExcecaoAoBuscarSalaInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> salaService.getSala(99L)
        );
    }

    @Test
    @DisplayName("Deve listar salas paginadas")
    void deveListarSalasPaginadasComSucesso() {
        var pageable = PageRequest.of(0, 10);
        var page = new PageImpl<>(List.of(salaSalva));

        when(repository.findAll(pageable)).thenReturn(page);

        var response = salaService.getSalas(pageable);

        assertNotNull(response);
        assertEquals(1, response.getContent().size());
        assertEquals(1L, response.getContent().getFirst().sala_id());

        verify(repository).findAll(pageable);
    }
}
