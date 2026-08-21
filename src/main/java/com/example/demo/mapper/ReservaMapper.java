package com.example.demo.mapper;

import com.example.demo.dto.ReservaResponseDto;
import com.example.demo.dto.ReservaResponseGetDto;
import com.example.demo.model.Reserva;

import java.util.List;

public class ReservaMapper {
    public static ReservaResponseDto toResponseDto(Reserva reserva) {
        return new ReservaResponseDto(
                reserva.getSala().getId(),
                reserva.getStatusReserva(),
                reserva.getSecao().getHorarioIntervalo()
        );
    }

    public static List<ReservaResponseGetDto> toResponseGetDtoList(List<Reserva> reservas) {
        return reservas.stream()
                .map(r->new ReservaResponseGetDto(r.getId(),r.getSecao().getHorarioIntervalo()))
                .toList();
    }
}
