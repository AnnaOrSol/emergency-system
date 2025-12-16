package com.example.responderservice.exception;

public class ResponderNotFoundException extends RuntimeException {
    public ResponderNotFoundException(Long id) {
        super("Responder not found with id " + id);
    }
}
