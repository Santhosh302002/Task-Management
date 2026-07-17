package com.freo.taskmanagement.interfaces.web.dto;

import com.freo.taskmanagement.domain.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateTaskRequest(
        @NotBlank(message = "title is required") String title,
        String description,
        TaskStatus status,
        @NotNull(message = "due_date is required")
        @Future(message = "due_date must be in the future") LocalDate dueDate
) {
}
