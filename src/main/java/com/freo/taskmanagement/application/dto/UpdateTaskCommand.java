package com.freo.taskmanagement.application.dto;

import com.freo.taskmanagement.domain.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskCommand(String title, String description, TaskStatus status, LocalDate dueDate) {
}
