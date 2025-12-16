package com.example.incidentservice.model;

import com.example.incidentservice.enums.IncidentStatus;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "incident_audit_log")
public class IncidentAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long incidentId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IncidentStatus oldStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IncidentStatus newStatus;

    @Column(nullable = false)
    private Instant timestamp;

    public IncidentAuditLog() {}

    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }

    public void setOldStatus(IncidentStatus oldStatus) {
        this.oldStatus = oldStatus;
    }

    public void setNewStatus(IncidentStatus newStatus) {
        this.newStatus=newStatus;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    // getters & setters
}
