package com.freo.taskmanagement.interfaces.web.dto;

import java.time.Instant;
import java.util.List;

public record ErrorResponse(String error, List<String> details, Instant timestamp) {

    public ErrorResponse(String error) {
        this(error, List.of(), Instant.now());
    }

    public ErrorResponse(String error, List<String> details) {
        this(error, details, Instant.now());
    }
}
