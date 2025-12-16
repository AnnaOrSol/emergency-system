package com.example.responderservice.mapper;

import com.example.responderservice.dto.ResponderResponse;
import com.example.responderservice.model.Responder;

public class ResponderMapper {

    public static ResponderResponse toResponse(Responder responder) {
        return new ResponderResponse(
                responder.getId(),
                responder.getName(),
                responder.isAvailable()
        );
    }
}
