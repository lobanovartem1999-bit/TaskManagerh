package ru.study.taskmanager.dto.task;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ru.study.taskmanager.model.TaskPriority;
import ru.study.taskmanager.model.TaskStatus;

import java.time.LocalDate;

@Schema(description = "Запрос на полное обновление задачи")
public record TaskUpdateRequest(
        @Schema(description = "Название задачи", example = "Купить продукты и бытовую химию")
        @NotBlank(message = "Название задачи обязательно")
        @Size(max = 160, message = "Название задачи не должно быть длиннее 160 символов")
        String title,

        @Schema(description = "Подробное описание задачи", example = "Молоко, хлеб, овощи, средство для посуды")
        @Size(max = 2000, message = "Описание задачи не должно быть длиннее 2000 символов")
        String description,

        @Schema(description = "Статус задачи", example = "IN_PROGRESS")
        @NotNull(message = "Статус задачи обязателен")
        TaskStatus status,

        @Schema(description = "Приоритет задачи", example = "HIGH")
        @NotNull(message = "Приоритет задачи обязателен")
        TaskPriority priority,

        @Schema(description = "Дата, к которой задачу желательно выполнить", example = "2026-05-20")
        LocalDate dueDate,

        @Schema(description = "ID пользователя-владельца", example = "1")
        @NotNull(message = "ID пользователя обязателен")
        Long userId,

        @Schema(description = "ID категории", example = "1")
        @NotNull(message = "ID категории обязателен")
        Long categoryId
) {
}
