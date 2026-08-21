package com.example.demo.validations.reserva.postReserva;

import com.example.demo.enums.StatusReserva;
import com.example.demo.exception.ValidacaoPostReservaException;
import com.example.demo.exception.ValidacaoPostReservaNaoMarcadaException;
import com.example.demo.model.Reserva;
import com.example.demo.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ReservaMarcadaValidation implements ValidacaoPostReserva {

    private final ReservaRepository reservaRepository;


    @Override
    public void validar(Reserva reserva) {
        if(reserva.getStatusReserva() != com.example.demo.enums.StatusReserva.MARCADA){

            Reserva reservaFixed =  reservaRepository.getById(reserva.getId());

            reservaFixed.setStatusReserva(StatusReserva.MARCADA);

            reservaRepository.save(reservaFixed);

            throw new ValidacaoPostReservaNaoMarcadaException("Reserva id:"+reserva.getId()+" esta com status diferente de MARCADA");
        }
    }
}
