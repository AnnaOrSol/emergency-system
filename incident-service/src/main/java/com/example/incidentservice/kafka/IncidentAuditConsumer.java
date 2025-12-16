package com.example.incidentservice.kafka;

import com.example.incidentservice.event.IncidentStateChangedEvent;
import com.example.incidentservice.model.IncidentAuditLog;
import com.example.incidentservice.repository.IncidentAuditRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class IncidentAuditConsumer {

    private final IncidentAuditRepository repository;
    private final ObjectMapper objectMapper;
    private static final Logger log =
            LoggerFactory.getLogger(IncidentAuditConsumer.class);

    public IncidentAuditConsumer(IncidentAuditRepository repository) {
        this.repository = repository;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @KafkaListener(
            topics = "incident-events",
            groupId = "audit-group"
    )
    public void consume(String message) throws JsonProcessingException {
        log.info("Received Kafka message: {}", message);
        try {
            IncidentStateChangedEvent event =
                    objectMapper.readValue(message, IncidentStateChangedEvent.class);

            IncidentAuditLog log = new IncidentAuditLog();
            log.setIncidentId(event.getIncidentId());
            log.setOldStatus(event.getOldStatus());
            log.setNewStatus(event.getNewStatus());
            log.setTimestamp(event.getTimestamp());

            repository.save(log);

        } catch (Exception e) {
            log.error("Failed to process audit event", e);
            throw e;
        }
    }
}
