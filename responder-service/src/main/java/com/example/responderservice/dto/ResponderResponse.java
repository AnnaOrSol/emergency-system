package com.example.responderservice.dto;

public class ResponderResponse {

    private final Long id;
    private final String name;
    private final boolean available;

    public ResponderResponse(Long id, String name, boolean available) {
        this.id = id;
        this.name = name;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }
}
