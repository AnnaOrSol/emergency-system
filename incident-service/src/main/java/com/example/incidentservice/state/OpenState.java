package com.example.incidentservice.state;

import com.example.incidentservice.enums.IncidentStatus;
import com.example.incidentservice.exception.InvalidIncidentStateException;
import com.example.incidentservice.model.Incident;

public class OpenState implements IncidentState {

    @Override
    public void assign(Incident incident) {
        incident.setStatus(IncidentStatus.ASSIGNED);
    }

    @Override
    public void close(Incident incident) {
        throw new InvalidIncidentStateException("Cannot close incident in OPEN state");
    }
}
