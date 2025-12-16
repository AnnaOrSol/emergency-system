package com.example.responderservice.service;

import com.example.responderservice.exception.NoResponderAvailableException;
import com.example.responderservice.model.Responder;
import com.example.responderservice.repository.ResponderRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ResponderService {

    private static final Logger log =
            LoggerFactory.getLogger(ResponderService.class);

    private final ResponderRepository repository;

    public ResponderService(ResponderRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Responder assignResponder() {

        Responder responder = repository
                .findFirstByAvailableTrueOrderByIdAsc()
                .orElseThrow(() -> {
                    log.warn("No responder available");
                    return new NoResponderAvailableException();
                });

        responder.setAvailable(false);
        Responder saved = repository.save(responder);

        log.info("Responder {} assigned", saved.getId());
        return saved;
    }

    @Transactional
    public void releaseResponder() {

        Responder responder = repository.findFirstByAvailableFalseOrderByIdAsc()
                .orElseThrow(() -> new RuntimeException("No assigned responder to release"));

        responder.setAvailable(true);
        repository.save(responder);

        log.info("Responder {} released", responder.getId());
    }

}
