package com.karpov.taskmanager.task.controller;

import com.karpov.taskmanager.task.dto.CreateTaskRequest;
import com.karpov.taskmanager.task.dto.TaskFilter;
import com.karpov.taskmanager.task.dto.TaskResponse;
import com.karpov.taskmanager.task.dto.UpdateTaskRequest;
import com.karpov.taskmanager.task.entity.Task;
import com.karpov.taskmanager.task.mapper.TaskMapper;
import com.karpov.taskmanager.task.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody CreateTaskRequest request) {
        Task task = service.createTask(TaskMapper.toCommand(request));
        return TaskMapper.toResponse(task);
    }

    @GetMapping
    public Page<TaskResponse> getAllTasks(@PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable,
                                          @ModelAttribute TaskFilter filter) {
        return service.getAllTasks(pageable, filter).map(TaskMapper::toResponse);
    }

    @GetMapping("/{id}")
    public TaskResponse getTask(@PathVariable Long id) {
        return TaskMapper.toResponse(service.getTask(id));
    }

    @PatchMapping("/{id}")
    public TaskResponse updateTask(@RequestBody UpdateTaskRequest request, @PathVariable Long id) {
        Task task = service.updateTask(TaskMapper.toCommand(request, id));
        return TaskMapper.toResponse(task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
    }

    @PostMapping("/{id}/complete")
    public TaskResponse completeTask(@PathVariable Long id) {
        return TaskMapper.toResponse(service.completeTask(id));
    }
}