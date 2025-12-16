package com.example.incidentservice.service;

import com.example.incidentservice.client.ResponderClient;
import com.example.incidentservice.dto.CreateIncidentRequest;
import com.example.incidentservice.dto.IncidentResponse;
import com.example.incidentservice.enums.IncidentStatus;
import com.example.incidentservice.event.IncidentStateChangedEvent;
import com.example.incidentservice.kafka.IncidentEventPublisher;
import com.example.incidentservice.model.Incident;
import com.example.incidentservice.repository.IncidentRepository;
import com.example.incidentservice.state.IncidentState;
import com.example.incidentservice.state.IncidentStateFactory;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.incidentservice.exception.IncidentNotFoundException;
import com.example.incidentservice.exception.IncidentNotFoundException;
import com.example.incidentservice.exception.ResponderUnavailableException;


@Service
public class IncidentService {

    private final IncidentRepository repository;
    private final ResponderClient responderClient;
    private static final Logger log =
            LoggerFactory.getLogger(IncidentService.class);
    private final IncidentEventPublisher eventPublisher;

    public IncidentService(
            IncidentRepository repository,
            ResponderClient responderClient,
            IncidentEventPublisher eventPublisher
    ) {
        this.repository = repository;
        this.responderClient = responderClient;
        this.eventPublisher = eventPublisher;
    }


    public IncidentResponse getIncidentById(Long id) {

        Incident incident = repository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        return new IncidentResponse(
                incident.getId(),
                incident.getType(),
                incident.getStatus(),
                incident.getCreatedAt()
        );
    }
    public IncidentResponse createIncident(CreateIncidentRequest request) {

        Incident incident = new Incident();
        incident.setType(request.getType());
        log.info("Creating incident of type {}", incident.getType());

        boolean assigned = responderClient.assignResponderIfAvailable();

        if (assigned) {
            incident.setStatus(IncidentStatus.ASSIGNED);
        } else {
            incident.setStatus(IncidentStatus.OPEN);
        }

        Incident saved = repository.save(incident);

        return new IncidentResponse(
                saved.getId(),
                saved.getType(),
                saved.getStatus(),
                saved.getCreatedAt()
        );
    }

    public IncidentResponse assignIncident(Long id) {

        Incident incident = repository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        log.info("Attempting to assign responder to incident {}", id);

        IncidentState state =
                IncidentStateFactory.fromStatus(incident.getStatus());
        state.assign(incident);

        boolean assigned = responderClient.assignResponderIfAvailable();

        if (!assigned) {
            throw new ResponderUnavailableException();
        }
        IncidentStatus oldStatus = IncidentStatus.OPEN;
        IncidentStatus newStatus = incident.getStatus(); // ASSIGNED

        eventPublisher.publishStateChange(
                incident.getId(),
                new IncidentStateChangedEvent(
                        incident.getId(),
                        oldStatus,
                        newStatus
                )
        );

        Incident saved = repository.save(incident);

        log.info("Incident {} assigned successfully", id);

        return new IncidentResponse(
                saved.getId(),
                saved.getType(),
                saved.getStatus(),
                saved.getCreatedAt()
        );
    }

    public IncidentResponse closeIncident(Long id) {

        Incident incident = repository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException(id));

        log.info("Attempting to close incident {}", id);

        IncidentStatus oldStatus = incident.getStatus();

        IncidentState state =
                IncidentStateFactory.fromStatus(incident.getStatus());

        state.close(incident);
        IncidentStatus newStatus = incident.getStatus();
        eventPublisher.publishStateChange(
                incident.getId(),
                new IncidentStateChangedEvent(
                        incident.getId(),
                        oldStatus,
                        newStatus
                )
        );

        responderClient.releaseResponder();

        Incident saved = repository.save(incident);

        log.info("Incident {} closed successfully", id);

        return new IncidentResponse(
                saved.getId(),
                saved.getType(),
                saved.getStatus(),
                saved.getCreatedAt()
        );
    }


}
