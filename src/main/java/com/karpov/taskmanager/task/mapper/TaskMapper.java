package com.karpov.taskmanager.task.mapper;

import com.karpov.taskmanager.task.command.CreateTaskCommand;
import com.karpov.taskmanager.task.command.UpdateTaskCommand;
import com.karpov.taskmanager.task.dto.CreateTaskRequest;
import com.karpov.taskmanager.task.dto.TaskResponse;
import com.karpov.taskmanager.task.dto.UpdateTaskRequest;
import com.karpov.taskmanager.task.entity.Task;

public class TaskMapper {

    public static TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.isCompleted(), task.getCreatedAt().toString());
    }

    public static CreateTaskCommand toCommand(CreateTaskRequest request) {
        return new CreateTaskCommand(request.title());
    }

    public static UpdateTaskCommand toCommand(UpdateTaskRequest request, Long id) {
        return new UpdateTaskCommand(id, request.title(), request.completed());
    }

}
