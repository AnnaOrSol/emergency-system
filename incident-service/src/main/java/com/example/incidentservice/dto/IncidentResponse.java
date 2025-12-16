package com.example.incidentservice.dto;

import com.example.incidentservice.enums.IncidentStatus;
import com.example.incidentservice.enums.IncidentType;

import java.time.Instant;

public class IncidentResponse {
    private Long id;
    private IncidentType type;
    private IncidentStatus status;
    private Instant createdAt;

    public IncidentResponse(Long id, IncidentType type, IncidentStatus status, Instant createdAt) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public IncidentType getType() { return type; }
    public IncidentStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
