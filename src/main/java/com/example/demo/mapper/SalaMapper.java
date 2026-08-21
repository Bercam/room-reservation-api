package com.example.demo.mapper;

import com.example.demo.dto.SalaGetResponseDto;
import com.example.demo.dto.SalaRequestDto;
import com.example.demo.dto.SalaResponseDto;
import com.example.demo.model.Sala;
import org.springframework.data.domain.Page;

public class SalaMapper {
    public static SalaResponseDto toResponseDto(Sala sala) {
        return new SalaResponseDto(sala.getId(),sala.getStatusSala());
    }

    public static SalaGetResponseDto toGetResponseDto(Sala sala) {
        return new SalaGetResponseDto(
                sala.getId(),
                sala.getStatusSala(),
                sala.getCapaciadade(),
                sala.getTotalReservas()
        );
    }

    public static Page<SalaGetResponseDto> toGetResponseDtoList(Page<Sala> page) {
        return page.map(s->new SalaGetResponseDto(
                s.getId(),
                s.getStatusSala(),
                s.getCapaciadade(),
                s.getTotalReservas()
        ));
    }
}
