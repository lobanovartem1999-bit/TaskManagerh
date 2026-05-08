package ru.study.taskmanager.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Пользователь")
public record UserResponse(
        @Schema(description = "ID пользователя", example = "1")
        Long id,

        @Schema(description = "Имя пользователя", example = "Иван Петров")
        String name,

        @Schema(description = "Email пользователя", example = "ivan.petrov@example.com")
        String email,

        @Schema(description = "Дата создания записи")
        Instant createdAt,

        @Schema(description = "Дата последнего обновления записи")
        Instant updatedAt
) {
}
