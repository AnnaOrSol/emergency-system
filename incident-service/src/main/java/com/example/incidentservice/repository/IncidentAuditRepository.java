package com.example.incidentservice.repository;

import com.example.incidentservice.model.IncidentAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentAuditRepository
        extends JpaRepository<IncidentAuditLog, Long> {
}
