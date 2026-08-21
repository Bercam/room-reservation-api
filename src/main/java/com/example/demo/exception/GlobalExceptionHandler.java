package com.example.demo.exception;

import com.example.demo.model.Reserva;
import com.example.demo.repository.ReservaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {




    @ExceptionHandler(ValidacaoPostReservaException.class)
    public ResponseEntity<ErroResposta> handlerValidacaoPostReservaException(ValidacaoPostReservaException ex) {
        verificaSeTemMessage(ex);
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Resourse not found",
                ex.getMessage()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(ValidacaoPostReservaNaoMarcadaException.class)
    public ResponseEntity<ErroResposta> handlerValidacaoPostReservaNaoMarcadaException(ValidacaoPostReservaNaoMarcadaException ex) {
        verificaSeTemMessage(ex);
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Invalid State of Reserva",
                ex.getMessage()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(ValidacaoPostSalaException.class)
    public ResponseEntity<ErroResposta> handlerValidacaoPostSalaException(ValidacaoPostSalaException ex) {
        verificaSeTemMessage(ex);
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Resourse not found",
                ex.getMessage()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(ValidacaoPostUsuarioException.class)
    public ResponseEntity<ErroResposta> handlerValidacaoPostUsuarioException(ValidacaoPostUsuarioException ex) {
        verificaSeTemMessage(ex);
        HttpStatus status = HttpStatus.BAD_REQUEST;

        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Resourse not found",
                ex.getMessage()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErroResposta> handlerNullPointerException(NullPointerException ex) {
        verificaSeTemMessage(ex);

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Resourse not found",
                ex.getMessage()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErroResposta> handlerEntityNotFoundException(EntityNotFoundException ex) {
        verificaSeTemMessage(ex);

        HttpStatus status = HttpStatus.NOT_FOUND;

        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Resource not found",
                ex.getMessage()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErroResposta> handlerRuntimeException(RuntimeException ex) {
        verificaSeTemMessage(ex);


        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;



        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Resourse not found",
                ex.getMessage()
        );

        return new ResponseEntity<>(errorResponse, status);
    }

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<ErroResposta> handlerThrowable(Throwable ex) {

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        String msg = (ex.getMessage() != null && !ex.getMessage().isEmpty()) ? ex.getMessage() : "An unexpected error occurred.  Error Type: "+ex.getClass().getName();

        ErroResposta errorResponse = new ErroResposta(
                status.value(),
                "Resourse not found",
                msg
        );

        return new ResponseEntity<>(errorResponse, status);
    }


    public void verificaSeTemMessage(Throwable ex){
        if (ex.getMessage().isEmpty()||ex.getMessage().isBlank()||ex.getMessage()==null){
            handlerThrowable(ex);
        }
    }
}
