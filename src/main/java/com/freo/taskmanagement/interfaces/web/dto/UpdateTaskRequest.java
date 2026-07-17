package com.freo.taskmanagement.interfaces.web.dto;

import com.freo.taskmanagement.domain.TaskStatus;
import jakarta.validation.constraints.Future;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        TaskStatus status,
        @Future(message = "due_date must be in the future") LocalDate dueDate
) {
}
