package ru.study.taskmanager.exception;

/**
 * Исключение для некорректных запросов, которые не являются ошибкой сервера.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
