package com.karpov.taskmanager.task.entity;

import com.karpov.taskmanager.task.exception.TaskValidationException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private boolean completed;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    protected Task() {
    }

    private Task(String title, Boolean completed, LocalDateTime createdAt) {
        this.title = title;
        this.completed = completed;
        this.createdAt = createdAt;
    }

    public static Task create(String title) {
        return new Task(title, false, LocalDateTime.now());
    }

    public void rename(String title) {
        String trimmed = title.trim();
        if (trimmed.isBlank()) {
            throw new TaskValidationException("title must not be blank");
        }
        this.title = trimmed;
    }

    public void complete(Boolean completed) {
        this.completed = completed;
    }
}