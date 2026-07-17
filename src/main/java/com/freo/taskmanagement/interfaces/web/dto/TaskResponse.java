package com.freo.taskmanagement.interfaces.web.dto;

import com.freo.taskmanagement.domain.TaskStatus;

import java.time.LocalDate;

public record TaskResponse(
        String id,
        String title,
        String description,
        TaskStatus status,
        LocalDate dueDate
) {
}
