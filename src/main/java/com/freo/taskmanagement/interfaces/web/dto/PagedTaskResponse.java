package com.freo.taskmanagement.interfaces.web.dto;

import java.util.List;

public record PagedTaskResponse(
        List<TaskResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
}
