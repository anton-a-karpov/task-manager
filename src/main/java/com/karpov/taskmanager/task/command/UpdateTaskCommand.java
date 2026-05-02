package com.karpov.taskmanager.task.command;

public record UpdateTaskCommand(Long id, String title, Boolean completed) {
}
