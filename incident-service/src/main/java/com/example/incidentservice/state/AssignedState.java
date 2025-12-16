package com.example.incidentservice.state;

import com.example.incidentservice.enums.IncidentStatus;
import com.example.incidentservice.exception.InvalidIncidentStateException;
import com.example.incidentservice.model.Incident;

public class AssignedState implements IncidentState {

    @Override
    public void assign(Incident incident) {
        throw new InvalidIncidentStateException("Incident already assigned");
    }

    @Override
    public void close(Incident incident) {
        incident.setStatus(IncidentStatus.CLOSED);
    }
}
