package ru.study.taskmanager.dto.category;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Запрос на создание категории")
public record CategoryCreateRequest(
        @Schema(description = "Название категории", example = "Дом")
        @NotBlank(message = "Название категории обязательно")
        @Size(max = 80, message = "Название категории не должно быть длиннее 80 символов")
        String name,

        @Schema(description = "Техническое имя для URL", example = "home")
        @NotBlank(message = "Slug категории обязателен")
        @Size(max = 80, message = "Slug категории не должен быть длиннее 80 символов")
        @Pattern(regexp = "^[a-z0-9-]+$", message = "Slug может содержать только латинские строчные буквы, цифры и дефисы")
        String slug,

        @Schema(description = "Описание категории", example = "Домашние дела и бытовые задачи")
        @Size(max = 500, message = "Описание категории не должно быть длиннее 500 символов")
        String description
) {
}
