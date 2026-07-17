package com.freo.taskmanagement.application;

import com.freo.taskmanagement.application.dto.CreateTaskCommand;
import com.freo.taskmanagement.application.dto.UpdateTaskCommand;
import com.freo.taskmanagement.domain.PageResult;
import com.freo.taskmanagement.domain.Task;
import com.freo.taskmanagement.domain.TaskStatus;


public interface TaskService {

    Task createTask(CreateTaskCommand command);

    Task getTask(String id);

    Task updateTask(String id, UpdateTaskCommand command);

    void deleteTask(String id);

    PageResult<Task> listTasks(TaskStatus statusFilter, int page, int size);
}
