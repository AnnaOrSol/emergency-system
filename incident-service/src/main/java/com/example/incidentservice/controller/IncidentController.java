package com.example.incidentservice.controller;

import com.example.incidentservice.dto.CreateIncidentRequest;
import com.example.incidentservice.dto.IncidentResponse;
import com.example.incidentservice.service.IncidentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @GetMapping("/{id}")
    public IncidentResponse getIncident(@PathVariable Long id) {
        return incidentService.getIncidentById(id);
    }

    @PostMapping
    public IncidentResponse createIncident(@Valid @RequestBody CreateIncidentRequest request) {
        return incidentService.createIncident(request);
    }

    @PostMapping("/{id}/assign")
    public IncidentResponse assignIncident(@PathVariable Long id) {
        return incidentService.assignIncident(id);
    }

    @PostMapping("/{id}/close")
    public IncidentResponse close(@PathVariable Long id) {
        return incidentService.closeIncident(id);
    }
}
