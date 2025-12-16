package com.example.incidentservice.state;

import com.example.incidentservice.model.Incident;

public interface IncidentState {

    void assign(Incident incident);

    void close(Incident incident);
}
