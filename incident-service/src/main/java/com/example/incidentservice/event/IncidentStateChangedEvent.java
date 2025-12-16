package com.example.incidentservice.event;

import com.example.incidentservice.enums.IncidentStatus;
import java.time.Instant;

public class IncidentStateChangedEvent {

    private Long incidentId;
    private IncidentStatus oldStatus;
    private IncidentStatus newStatus;
    private Instant timestamp;

    public IncidentStateChangedEvent() {
    }

    public IncidentStateChangedEvent(
            Long incidentId,
            IncidentStatus oldStatus,
            IncidentStatus newStatus
    ) {
        this.incidentId = incidentId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.timestamp = Instant.now();
    }


    public Long getIncidentId() {
        return incidentId;
    }

    public IncidentStatus getOldStatus() {
        return oldStatus;
    }

    public IncidentStatus getNewStatus() {
        return newStatus;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }
    public void setOldStatus(IncidentStatus oldStatus) { this.oldStatus = oldStatus; }
    public void setNewStatus(IncidentStatus newStatus) { this.newStatus = newStatus; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
