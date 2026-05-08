package ru.study.taskmanager.dto.error;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Map;

/**
 * Единый формат ошибки API.
 *
 * Благодаря этому frontend, Postman или Swagger получают понятную структуру,
 * а не случайный HTML или длинный stack trace.
 */
@Schema(description = "Ошибка API")
public record ApiError(
        @Schema(description = "Время ошибки")
        Instant timestamp,

        @Schema(description = "HTTP-статус", example = "404")
        int status,

        @Schema(description = "Короткое название ошибки", example = "Not Found")
        String error,

        @Schema(description = "Сообщение для разработчика/пользователя", example = "Задача с id=100 не найдена")
        String message,

        @Schema(description = "URL, на котором произошла ошибка", example = "/api/tasks/100")
        String path,

        @Schema(description = "Ошибки валидации по полям")
        Map<String, String> validationErrors
) {
}
