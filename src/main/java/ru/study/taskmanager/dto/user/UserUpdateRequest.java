package ru.study.taskmanager.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Запрос на обновление пользователя")
public record UserUpdateRequest(
        @Schema(description = "Новое имя пользователя", example = "Иван Иванов")
        @NotBlank(message = "Имя пользователя обязательно")
        @Size(max = 100, message = "Имя пользователя не должно быть длиннее 100 символов")
        String name,

        @Schema(description = "Новый email пользователя", example = "ivan.ivanov@example.com")
        @NotBlank(message = "Email обязателен")
        @Email(message = "Email должен быть корректным")
        @Size(max = 160, message = "Email не должен быть длиннее 160 символов")
        String email
) {
}
