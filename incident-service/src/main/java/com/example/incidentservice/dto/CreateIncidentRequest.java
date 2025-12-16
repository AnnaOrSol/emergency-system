package com.example.incidentservice.dto;

import com.example.incidentservice.enums.IncidentType;
import jakarta.validation.constraints.NotNull;

public class CreateIncidentRequest {

    @NotNull
    private IncidentType type;

    public IncidentType getType() { return type; }
    public void setType(IncidentType type) { this.type = type; }
}
