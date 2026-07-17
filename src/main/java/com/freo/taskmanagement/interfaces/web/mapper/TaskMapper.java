package com.freo.taskmanagement.interfaces.web.mapper;

import com.freo.taskmanagement.application.dto.CreateTaskCommand;
import com.freo.taskmanagement.application.dto.UpdateTaskCommand;
import com.freo.taskmanagement.domain.PageResult;
import com.freo.taskmanagement.domain.Task;
import com.freo.taskmanagement.interfaces.web.dto.CreateTaskRequest;
import com.freo.taskmanagement.interfaces.web.dto.PagedTaskResponse;
import com.freo.taskmanagement.interfaces.web.dto.TaskResponse;
import com.freo.taskmanagement.interfaces.web.dto.UpdateTaskRequest;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public CreateTaskCommand toCommand(CreateTaskRequest request) {
        return new CreateTaskCommand(request.title(), request.description(), request.status(), request.dueDate());
    }

    public UpdateTaskCommand toCommand(UpdateTaskRequest request) {
        return new UpdateTaskCommand(request.title(), request.description(), request.status(), request.dueDate());
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(), task.getStatus(), task.getDueDate());
    }

    public PagedTaskResponse toPagedResponse(PageResult<Task> pageResult) {
        return new PagedTaskResponse(
                pageResult.content().stream().map(this::toResponse).toList(),
                pageResult.page(),
                pageResult.size(),
                pageResult.totalElements(),
                pageResult.totalPages()
        );
    }
}
