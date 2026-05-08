package ru.study.taskmanager.dto.task;

import io.swagger.v3.oas.annotations.media.Schema;
import ru.study.taskmanager.dto.category.CategoryResponse;
import ru.study.taskmanager.dto.user.UserShortResponse;
import ru.study.taskmanager.model.TaskPriority;
import ru.study.taskmanager.model.TaskStatus;

import java.time.Instant;
import java.time.LocalDate;

@Schema(description = "Задача")
public record TaskResponse(
        @Schema(description = "ID задачи", example = "1")
        Long id,

        @Schema(description = "Название задачи", example = "Купить продукты")
        String title,

        @Schema(description = "Описание задачи", example = "Молоко, хлеб, овощи")
        String description,

        @Schema(description = "Техническое значение статуса", example = "TODO")
        TaskStatus status,

        @Schema(description = "Русское название статуса", example = "К выполнению")
        String statusTitle,

        @Schema(description = "Техническое значение приоритета", example = "MEDIUM")
        TaskPriority priority,

        @Schema(description = "Русское название приоритета", example = "Средний")
        String priorityTitle,

        @Schema(description = "Плановая дата выполнения", example = "2026-05-20")
        LocalDate dueDate,

        @Schema(description = "Пользователь-владелец")
        UserShortResponse user,

        @Schema(description = "Категория")
        CategoryResponse category,

        @Schema(description = "Дата создания записи")
        Instant createdAt,

        @Schema(description = "Дата последнего обновления записи")
        Instant updatedAt
) {
}
