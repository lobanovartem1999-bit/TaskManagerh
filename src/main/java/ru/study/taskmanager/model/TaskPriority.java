package ru.study.taskmanager.model;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Приоритет задачи.
 */
@Schema(description = "Приоритет задачи")
public enum TaskPriority {
    LOW("Низкий"),
    MEDIUM("Средний"),
    HIGH("Высокий");

    private final String title;

    TaskPriority(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
