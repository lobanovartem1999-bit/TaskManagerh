package ru.study.taskmanager.model;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Статус задачи.
 *
 * В базе enum хранится как строка, например TODO или DONE.
 * Так безопаснее, чем хранить порядковый номер enum: порядок констант может поменяться.
 */
@Schema(description = "Статус задачи")
public enum TaskStatus {
    TODO("К выполнению"),
    IN_PROGRESS("В работе"),
    DONE("Готово");

    private final String title;

    TaskStatus(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
