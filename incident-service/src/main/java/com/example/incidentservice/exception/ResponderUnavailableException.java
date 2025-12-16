package com.example.incidentservice.exception;

public class ResponderUnavailableException extends RuntimeException {
    public ResponderUnavailableException() {
        super("No responder available at the moment");
    }
}
