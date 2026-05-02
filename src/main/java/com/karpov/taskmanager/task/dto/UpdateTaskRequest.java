package com.karpov.taskmanager.task.dto;

public record UpdateTaskRequest(
        String title,
        Boolean completed) {
}
