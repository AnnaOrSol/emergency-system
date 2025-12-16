package com.example.incidentservice.client;

import com.example.incidentservice.dto.ResponderResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

import java.util.HashMap;
import java.util.Map;

@Component
public class ResponderClient {

    private final RestTemplate restTemplate;

    @Value("${responder.service.base-url}")
    private String responderServiceBaseUrl;

    public ResponderClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean assignResponderIfAvailable() {

        ResponderResponse[] responders =
                restTemplate.getForObject(
                        responderServiceBaseUrl + "/responders/available",
                        ResponderResponse[].class
                );

        if (responders == null || responders.length == 0) {
            return false;
        }

        Long responderId = responders[0].getId();

        Map<String, Boolean> request = new HashMap<>();
        request.put("available", false);

        restTemplate.put(
                responderServiceBaseUrl + "/responders/" + responderId + "/availability",
                request
        );

        return true;
    }

    public void releaseResponder() {
        restTemplate.put(
                responderServiceBaseUrl + "/responders/release",
                null
        );
    }


}
