package com.freo.taskmanagement.interfaces.web;

import com.freo.taskmanagement.application.TaskService;
import com.freo.taskmanagement.domain.Task;
import com.freo.taskmanagement.domain.TaskStatus;
import com.freo.taskmanagement.interfaces.web.dto.CreateTaskRequest;
import com.freo.taskmanagement.interfaces.web.dto.PagedTaskResponse;
import com.freo.taskmanagement.interfaces.web.dto.TaskResponse;
import com.freo.taskmanagement.interfaces.web.dto.UpdateTaskRequest;
import com.freo.taskmanagement.interfaces.web.mapper.TaskMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
        Task created = taskService.createTask(taskMapper.toCommand(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(taskMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable String id) {
        Task task = taskService.getTask(id);
        return ResponseEntity.ok(taskMapper.toResponse(task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable String id, @Valid @RequestBody UpdateTaskRequest request) {
        Task updated = taskService.updateTask(id, taskMapper.toCommand(request));
        return ResponseEntity.ok(taskMapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable String id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<PagedTaskResponse> listTasks(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "1000000") int size
    ) {
        return ResponseEntity.ok(taskMapper.toPagedResponse(taskService.listTasks(status, page, size)));
    }
}
