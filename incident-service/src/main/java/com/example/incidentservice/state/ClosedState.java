package com.example.incidentservice.state;

import com.example.incidentservice.exception.InvalidIncidentStateException;
import com.example.incidentservice.model.Incident;

public class ClosedState implements IncidentState {

    @Override
    public void assign(Incident incident) {
        throw new InvalidIncidentStateException("Cannot assign closed incident");
    }

    @Override
    public void close(Incident incident) {
        throw new InvalidIncidentStateException("Incident already closed");
    }
}
