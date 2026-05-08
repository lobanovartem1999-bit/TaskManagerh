package ru.study.taskmanager.exception;

/**
 * Исключение для конфликтов бизнес-правил.
 * Например: нельзя создать двух пользователей с одинаковым email.
 */
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}
