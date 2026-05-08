package ru.study.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главная точка входа в приложение.
 *
 * @SpringBootApplication включает сразу несколько важных механизмов:
 * - автоконфигурацию Spring Boot;
 * - поиск компонентов через @Component, @Service, @Repository, @Controller;
 * - возможность запускать приложение как обычный Java main-класс.
 */
@SpringBootApplication
public class TaskManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
    }
}
