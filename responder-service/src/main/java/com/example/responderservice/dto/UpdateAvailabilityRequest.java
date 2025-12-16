package com.example.responderservice.dto;

public class UpdateAvailabilityRequest {

    private boolean available;

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
