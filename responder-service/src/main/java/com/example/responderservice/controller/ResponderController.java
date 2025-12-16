package com.example.responderservice.controller;

import com.example.responderservice.dto.CreateResponderRequest;
import com.example.responderservice.dto.ResponderResponse;
import com.example.responderservice.exception.ResponderNotFoundException;
import com.example.responderservice.mapper.ResponderMapper;
import com.example.responderservice.model.Responder;
import com.example.responderservice.repository.ResponderRepository;
import com.example.responderservice.service.ResponderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.responderservice.dto.UpdateAvailabilityRequest;
import java.util.Optional;

import java.util.List;

@RestController
@RequestMapping("/responders")
public class ResponderController {

    private final ResponderRepository repository;
    private final ResponderService responderService;

    public ResponderController(ResponderRepository repository,
                               ResponderService responderService) {
        this.repository = repository;
        this.responderService = responderService;
    }

    @PostMapping
    public ResponderResponse create(@RequestBody CreateResponderRequest request) {

        Responder responder = new Responder();
        responder.setName(request.getName());
        responder.setAvailable(false);

        Responder saved = repository.save(responder);
        return ResponderMapper.toResponse(saved);
    }

    @GetMapping("/available")
    public List<ResponderResponse> getAvailable() {
        return repository.findByAvailableTrue()
                .stream()
                .map(ResponderMapper::toResponse)
                .toList();
    }

    @PutMapping("/{id}/availability")
    public ResponderResponse updateAvailability(
            @PathVariable Long id,
            @RequestBody UpdateAvailabilityRequest request
    ) {
        Responder responder = repository.findById(id)
                .orElseThrow(() -> new ResponderNotFoundException(id));

        responder.setAvailable(request.isAvailable());

        Responder saved = repository.save(responder);
        return ResponderMapper.toResponse(saved);
    }


    @PostMapping("/assign")
    public ResponderResponse assignResponder() {
        return ResponderMapper.toResponse(
                responderService.assignResponder()
        );
    }

    @PutMapping("/release")
    public void releaseResponder() {
        responderService.releaseResponder();
    }
}
