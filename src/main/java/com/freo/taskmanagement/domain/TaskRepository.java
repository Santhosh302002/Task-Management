package com.freo.taskmanagement.domain;

import java.util.Optional;


public interface TaskRepository {

    Task save(Task task);

    Optional<Task> findById(String id);

    void deleteById(String id);

    boolean existsById(String id);

    PageResult<Task> findAll(TaskStatus statusFilter, int page, int size);
}
