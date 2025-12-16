package com.example.responderservice.exception;

public class NoResponderAvailableException extends RuntimeException {
    public NoResponderAvailableException() {
        super("No responder available");
    }
}
