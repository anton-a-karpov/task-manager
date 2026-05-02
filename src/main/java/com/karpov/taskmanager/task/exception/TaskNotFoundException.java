package com.karpov.taskmanager.task.exception;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException(Long id) {
        super("task with id=" + id + " not found");
    }
}
