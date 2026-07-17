package com.freo.taskmanagement.application;

import com.freo.taskmanagement.application.dto.CreateTaskCommand;
import com.freo.taskmanagement.application.dto.UpdateTaskCommand;
import com.freo.taskmanagement.domain.PageResult;
import com.freo.taskmanagement.domain.Task;
import com.freo.taskmanagement.domain.TaskRepository;
import com.freo.taskmanagement.domain.TaskStatus;
import com.freo.taskmanagement.domain.exception.InvalidTaskException;
import com.freo.taskmanagement.domain.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(CreateTaskCommand command) {
        Task task = Task.create(command.title(), command.description(), command.status(), command.dueDate());
        return taskRepository.save(task);
    }

    @Override
    public Task getTask(String id) {
        return findExisting(id);
    }

    @Override
    public Task updateTask(String id, UpdateTaskCommand command) {
        Task task = findExisting(id);

        if (command.title() != null) {
            task.changeTitle(command.title());
        }
        if (command.description() != null) {
            task.changeDescription(command.description());
        }
        if (command.status() != null) {
            task.changeStatus(command.status());
        }
        if (command.dueDate() != null) {
            task.changeDueDate(command.dueDate());
        }

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(String id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }

    @Override
    public PageResult<Task> listTasks(TaskStatus statusFilter, int page, int size) {
        if (page < 0) {
            throw new InvalidTaskException("page must not be negative");
        }
        if (size <= 0) {
            throw new InvalidTaskException("size must be positive");
        }
        return taskRepository.findAll(statusFilter, page, size);
    }

    private Task findExisting(String id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
