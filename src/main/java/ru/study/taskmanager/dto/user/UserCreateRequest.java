package ru.study.taskmanager.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO для создания пользователя.
 *
 * record удобен для DTO: поля неизменяемые, конструктор и getter-методы Java создает сама.
 */
@Schema(description = "Запрос на создание пользователя")
public record UserCreateRequest(
        @Schema(description = "Имя пользователя", example = "Иван Петров")
        @NotBlank(message = "Имя пользователя обязательно")
        @Size(max = 100, message = "Имя пользователя не должно быть длиннее 100 символов")
        String name,

        @Schema(description = "Email пользователя", example = "ivan.petrov@example.com")
        @NotBlank(message = "Email обязателен")
        @Email(message = "Email должен быть корректным")
        @Size(max = 160, message = "Email не должен быть длиннее 160 символов")
        String email
) {
}
