package com.karpov.taskmanager.task.dto;

public record TaskResponse(Long id, String title, Boolean completed, String createdAt) {
}
