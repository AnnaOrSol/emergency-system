package com.example.incidentservice.state;

import com.example.incidentservice.enums.IncidentStatus;

public class IncidentStateFactory {

    public static IncidentState fromStatus(IncidentStatus status) {
        return switch (status) {
            case OPEN -> new OpenState();
            case ASSIGNED -> new AssignedState();
            case CLOSED -> new ClosedState();
        };
    }
}
