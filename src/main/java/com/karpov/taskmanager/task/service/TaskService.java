package com.karpov.taskmanager.task.service;

import com.karpov.taskmanager.task.command.CreateTaskCommand;
import com.karpov.taskmanager.task.command.UpdateTaskCommand;
import com.karpov.taskmanager.task.dto.TaskFilter;
import com.karpov.taskmanager.task.entity.Task;
import com.karpov.taskmanager.task.exception.TaskNotFoundException;
import com.karpov.taskmanager.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    public Task createTask(CreateTaskCommand command) {
        Task task = Task.create(command.title());
        return repository.save(task);
    }

    public Page<Task> getAllTasks(Pageable pageable, TaskFilter filter) {
        return repository.findWithFilters(filter.title(), filter.completed(), pageable);
    }

    public Task getTask(Long id) {
        return findByIdOrThrow(id);
    }

    public Task updateTask(UpdateTaskCommand command) {
        Task task = findByIdOrThrow(command.id());

        if (command.title() != null) {
            task.rename(command.title());
        }

        if (command.completed() != null) {
            task.complete(command.completed());
        }

        return repository.save(task);
    }

    public void deleteTask(Long id) {
        Task task = findByIdOrThrow(id);
        repository.delete(task);
    }

    public Task completeTask(Long id) {
        Task task = findByIdOrThrow(id);
        task.complete(true);
        return repository.save(task);
    }

    private Task findByIdOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }
}