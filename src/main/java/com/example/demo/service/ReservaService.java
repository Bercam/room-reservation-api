package com.example.demo.service;

import com.example.demo.dto.ReservaRequestDeleteDto;
import com.example.demo.dto.ReservaRequestDto;
import com.example.demo.dto.ReservaResponseDto;
import com.example.demo.dto.ReservaResponseGetDto;
import com.example.demo.enums.StatusReserva;
import com.example.demo.exception.ValidacaoPostReservaException;
import com.example.demo.mapper.ReservaMapper;
import com.example.demo.model.Reserva;
import com.example.demo.model.Sala;
import com.example.demo.model.Secao;
import com.example.demo.model.Usuario;
import com.example.demo.repository.ReservaRepository;
import com.example.demo.repository.SalaRepository;
import com.example.demo.repository.SecaoRepository;
import com.example.demo.repository.UsuarioRespository;
import com.example.demo.validations.reserva.cancelaReserva.ValidacaoCancelaReserva;
import com.example.demo.validations.reserva.postReserva.ValidacaoPostReserva;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository reservaRepository;

    private final SalaRepository salaRepository;

    private final UsuarioRespository usuarioRespository;

    private final SecaoRepository secaoRepository;

    private final List<ValidacaoPostReserva> validacaoPostReserva;

    private final List<ValidacaoCancelaReserva> validacaoCancelaReservas;

    @Transactional
    public ReservaResponseDto postReserva(@Valid ReservaRequestDto dto) {

        Optional<Sala> optionalSala = salaRepository.findById(dto.salaId());

        Optional<Usuario> optionalUsuario = usuarioRespository.findById(dto.usuarioId());

        Optional<Secao> optionalSecao = secaoRepository.findById(dto.secaoId());



        Reserva reserva = new Reserva(optionalSala.get(),optionalUsuario.get(),optionalSecao.get());

        validacaoPostReserva.forEach(v-> v.validar(reserva));

        reservaRepository.save(reserva);

        return ReservaMapper.toResponseDto(reserva);
    }

    public void cancelarReserva(@Valid ReservaRequestDeleteDto dto) {

        Reserva reserva = reservaRepository.findById(dto.id()).orElseThrow(()->new ValidacaoPostReservaException("Impossivel achar Reserva"));

        reserva.setStatusReserva(StatusReserva.CANCELADA);

        Secao secao = reserva.getSecao();

        secao.getReservas().remove(reserva);

        Sala sala = reserva.getSala();

        sala.getReservas().remove(reserva);

        secaoRepository.save(secao);
        salaRepository.save(sala);

        validacaoCancelaReservas.forEach(v-> v.validar(reserva));

        reservaRepository.save(reserva);
    }

    public List<ReservaResponseGetDto> getReservasPorSala(Long idSala) {

        List<Reserva> reservas = reservaRepository.findAllBySalaId(idSala);


        return ReservaMapper.toResponseGetDtoList(reservas);
    }
}
