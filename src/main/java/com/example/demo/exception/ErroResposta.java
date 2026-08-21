package com.example.demo.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ErroResposta {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;


    public ErroResposta(int status, String error, String message) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.message = message;

    }

    // Getters e Setters
    public LocalDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMessage() { return message; }

}