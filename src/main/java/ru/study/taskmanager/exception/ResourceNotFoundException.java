package ru.study.taskmanager.exception;

/**
 * Исключение для ситуаций, когда запись не найдена.
 * Например: пользователь с id=100 не существует.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
