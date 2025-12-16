package com.example.incidentservice.kafka;

import com.example.incidentservice.event.IncidentStateChangedEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class IncidentEventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private static final Logger log =
            LoggerFactory.getLogger(IncidentEventPublisher.class);
    public IncidentEventPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void publishStateChange(Long incidentId, IncidentStateChangedEvent event) {
        try {
            String payload = objectMapper.writeValueAsString(event);
            log.info("Publishing incident event to Kafka: {}", payload);
            kafkaTemplate.send(
                    "incident-events",
                    incidentId.toString(),
                    payload
            );

        } catch (JsonProcessingException e) {
            throw new RuntimeException(
                    "Failed to serialize IncidentStateChangedEvent",
                    e
            );
        }
    }
}
