package com.freo.taskmanagement.domain;

import com.freo.taskmanagement.domain.exception.InvalidTaskException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;


public class Task {

    private final String id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDate dueDate;

    private Task(String id, String title, String description, TaskStatus status, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
    }

    public static Task create(String title, String description, TaskStatus status, LocalDate dueDate) {
        Task task = new Task(UUID.randomUUID().toString(), null, description, TaskStatus.PENDING, null);
        task.changeTitle(title);
        task.changeDueDate(dueDate);
        task.changeStatus(status != null ? status : TaskStatus.PENDING);
        return task;
    }


    public static Task reconstitute(String id, String title, String description, TaskStatus status, LocalDate dueDate) {
        requireTitle(title);
        Objects.requireNonNull(dueDate, "dueDate must not be null");
        return new Task(id, title, description, status != null ? status : TaskStatus.PENDING, dueDate);
    }

    public void changeTitle(String newTitle) {
        requireTitle(newTitle);
        this.title = newTitle.trim();
    }

    public void changeDescription(String newDescription) {
        this.description = newDescription;
    }

    public void changeStatus(TaskStatus newStatus) {
        this.status = Objects.requireNonNullElse(newStatus, TaskStatus.PENDING);
    }

    public void changeDueDate(LocalDate newDueDate) {
        Objects.requireNonNull(newDueDate, "dueDate must not be null");
        if (newDueDate.isBefore(LocalDate.now())) {
            throw new InvalidTaskException("dueDate must be today or in the future");
        }
        this.dueDate = newDueDate;
    }

    private static void requireTitle(String candidate) {
        if (candidate == null || candidate.isBlank()) {
            throw new InvalidTaskException("title must not be blank");
        }
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task task)) return false;
        return id.equals(task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
