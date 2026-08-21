package com.example.demo.controller.v1;

import com.example.demo.dto.ReservaRequestDeleteDto;
import com.example.demo.dto.ReservaRequestDto;
import com.example.demo.dto.ReservaResponseDto;
import com.example.demo.dto.ReservaResponseGetDto;
import com.example.demo.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Period;
import java.util.List;

@RequestMapping("/reserva")
@RestController
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService service;

    @PostMapping
    ResponseEntity<ReservaResponseDto> postReserva(@Valid @RequestBody ReservaRequestDto dto){


        ReservaResponseDto responseDto = service.postReserva(dto);

        return ResponseEntity.ok(responseDto);
    }

    @PutMapping
    ResponseEntity cancelarReserva(@Valid @RequestBody ReservaRequestDeleteDto dto){
        service.cancelarReserva(dto);

        return ResponseEntity.ok().build();
    }


    @GetMapping
    ResponseEntity<List<ReservaResponseGetDto>> getReservasPorSala(@PathVariable Long idSala){
       return ResponseEntity.ok(service.getReservasPorSala(idSala));
    }


}
