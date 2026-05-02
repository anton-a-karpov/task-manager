package com.karpov.taskmanager.task.dto;

public record TaskFilter(
        String title,
        Boolean completed
) {
    public TaskFilter {
        title = normalizeText(title);
    }

    private static String normalizeText(String value) {
        if (value == null || value.isBlank()) {
            return "";
        } else {
            return value.trim();
        }
    }
}