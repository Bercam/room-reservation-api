package com.example.demo.service;

import com.example.demo.dto.ReservaRequestDeleteDto;
import com.example.demo.dto.ReservaRequestDto;
import com.example.demo.dto.ReservaResponseDto;
import com.example.demo.enums.StatusReserva;
import com.example.demo.exception.ValidacaoPostReservaException;
import com.example.demo.model.*;
import com.example.demo.repository.ReservaRepository;
import com.example.demo.repository.SalaRepository;
import com.example.demo.repository.SecaoRepository;
import com.example.demo.repository.UsuarioRespository;
import com.example.demo.validations.reserva.cancelaReserva.ValidacaoCancelaReserva;
import com.example.demo.validations.reserva.postReserva.ValidacaoPostReserva;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @Mock
    private SalaRepository salaRepository;

    @Mock
    private UsuarioRespository usuarioRepository;

    @Mock
    private SecaoRepository secaoRepository;

    @Mock
    private ValidacaoPostReserva postValidator;

    @Mock
    private ValidacaoCancelaReserva cancelValidator;

    private ReservaService reservaService;

    private Sala sala;
    private Usuario usuario;
    private Secao secao;
    private Reserva reserva;

    @BeforeEach
    void setUp() {
        reservaService = new ReservaService(
                reservaRepository,
                salaRepository,
                usuarioRepository,
                secaoRepository,
                List.of(postValidator),
                List.of(cancelValidator)
        );

        var instituicao = new Instituicao();
        instituicao.setId(1L);

        sala = new Sala(30, instituicao);
        sala.setId(1L);
        sala.setReservas(new ArrayList<>());

        usuario = new Usuario("João Silva");
        usuario.setId(1L);
        usuario.setEmail("joao@email.com");
        usuario.setReservas(new ArrayList<>());

        secao = new Secao();
        secao.setId(1L);
        secao.setReservas(new ArrayList<>());
        secao.setSala(sala);

        reserva = new Reserva(sala, usuario, secao);
        reserva.setId(1L);
    }

    @Test
    @DisplayName("Deve criar reserva com sucesso")
    void deveCriarReservaComSucesso() {
        var dto = new ReservaRequestDto(1L, 1L, 1L);

        when(salaRepository.findById(1L)).thenReturn(Optional.of(sala));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(secaoRepository.findById(1L)).thenReturn(Optional.of(secao));
        when(reservaRepository.save(any(Reserva.class))).thenReturn(reserva);

        ReservaResponseDto response = reservaService.postReserva(dto);

        assertNotNull(response);
        assertEquals(1L, response.sala_id());

        verify(postValidator).validar(any(Reserva.class));
        verify(reservaRepository).save(any(Reserva.class));
    }

    @Test
    @DisplayName("Deve propagar erro quando sala não existir")
    void deveLancarExcecaoQuandoSalaNaoExistir() {
        var dto = new ReservaRequestDto(99L, 1L, 1L);

        when(salaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> reservaService.postReserva(dto)
        );

        verify(reservaRepository, never()).save(any(Reserva.class));
    }

    @Test
    @DisplayName("Deve propagar erro quando usuário não existir")
    void deveLancarExcecaoQuandoUsuarioNaoExistir() {
        var dto = new ReservaRequestDto(1L, 99L, 1L);

        when(salaRepository.findById(1L)).thenReturn(Optional.of(sala));
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> reservaService.postReserva(dto)
        );

        verify(reservaRepository, never()).save(any(Reserva.class));
    }

    @Test
    @DisplayName("Deve cancelar reserva com sucesso")
    void deveCancelarReservaComSucesso() {
        var dto = new ReservaRequestDeleteDto(1L);

        sala.getReservas().add(reserva);
        secao.getReservas().add(reserva);

        when(reservaRepository.findById(1L)).thenReturn(Optional.of(reserva));
        when(secaoRepository.save(any(Secao.class))).thenReturn(secao);
        when(salaRepository.save(any(Sala.class))).thenReturn(sala);
        when(reservaRepository.save(any(Reserva.class))).thenReturn(reserva);

        reservaService.cancelarReserva(dto);

        assertEquals(StatusReserva.CANCELADA, reserva.getStatusReserva());
        assertFalse(sala.getReservas().contains(reserva));
        assertFalse(secao.getReservas().contains(reserva));

        verify(cancelValidator).validar(reserva);
        verify(reservaRepository).save(reserva);
    }

    @Test
    @DisplayName("Deve lançar exceção ao cancelar reserva inexistente")
    void deveLancarExcecaoAoCancelarReservaInexistente() {
        when(reservaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(
                ValidacaoPostReservaException.class,
                () -> reservaService.cancelarReserva(new ReservaRequestDeleteDto(99L))
        );

        verify(reservaRepository, never()).save(any(Reserva.class));
    }

    @Test
    @DisplayName("Deve listar reservas por sala")
    void deveListarReservasPorSalaComSucesso() {
        when(reservaRepository.findAllBySalaId(1L)).thenReturn(List.of(reserva));

        var response = reservaService.getReservasPorSala(1L);

        assertNotNull(response);
        assertEquals(1, response.size());

        verify(reservaRepository).findAllBySalaId(1L);
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver reservas")
    void deveRetornarListaVaziaQuandoNaoHouverReservas() {
        when(reservaRepository.findAllBySalaId(99L)).thenReturn(List.of());

        var response = reservaService.getReservasPorSala(99L);

        assertNotNull(response);
        assertTrue(response.isEmpty());
    }
}
