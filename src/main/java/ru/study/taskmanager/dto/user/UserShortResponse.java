package ru.study.taskmanager.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Короткая версия пользователя для вложения в ответ задачи.
 */
@Schema(description = "Краткая информация о пользователе")
public record UserShortResponse(
        @Schema(description = "ID пользователя", example = "1")
        Long id,

        @Schema(description = "Имя пользователя", example = "Иван Петров")
        String name,

        @Schema(description = "Email пользователя", example = "ivan.petrov@example.com")
        String email
) {
}
