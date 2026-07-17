package com.freo.taskmanagement.infrastructure.persistence;

import com.freo.taskmanagement.domain.PageResult;
import com.freo.taskmanagement.domain.Task;
import com.freo.taskmanagement.domain.TaskRepository;
import com.freo.taskmanagement.domain.TaskStatus;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;


@Repository
public class InMemoryTaskRepository implements TaskRepository {

    private final Map<String, Task> store = new ConcurrentHashMap<>();

    @Override
    public Task save(Task task) {
        store.put(task.getId(), task);
        return task;
    }

    @Override
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void deleteById(String id) {
        store.remove(id);
    }

    @Override
    public boolean existsById(String id) {
        return store.containsKey(id);
    }

    @Override
    public PageResult<Task> findAll(TaskStatus statusFilter, int page, int size) {
        List<Task> matching = store.values().stream()
                .filter(task -> statusFilter == null || task.getStatus() == statusFilter)
                .sorted(Comparator.comparing(Task::getDueDate).thenComparing(Task::getId))
                .toList();

        long totalElements = matching.size();
        int fromIndex = Math.min(page * size, matching.size());
        int toIndex = Math.min(fromIndex + size, matching.size());

        return new PageResult<>(matching.subList(fromIndex, toIndex), page, size, totalElements);
    }
}
