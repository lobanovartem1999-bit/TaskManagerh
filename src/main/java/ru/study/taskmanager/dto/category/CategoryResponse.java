package ru.study.taskmanager.dto.category;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Категория")
public record CategoryResponse(
        @Schema(description = "ID категории", example = "1")
        Long id,

        @Schema(description = "Название категории", example = "Дом")
        String name,

        @Schema(description = "Техническое имя для URL", example = "home")
        String slug,

        @Schema(description = "Описание категории", example = "Домашние дела и бытовые задачи")
        String description,

        @Schema(description = "Дата создания записи")
        Instant createdAt,

        @Schema(description = "Дата последнего обновления записи")
        Instant updatedAt
) {
}
