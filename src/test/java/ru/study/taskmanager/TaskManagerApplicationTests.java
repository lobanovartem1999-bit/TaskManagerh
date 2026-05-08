package ru.study.taskmanager;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Базовый smoke-test.
 *
 * Он проверяет, что Spring-контекст поднимается, все бины создаются,
 * а конфигурация приложения не содержит грубых ошибок.
 */
@SpringBootTest
@ActiveProfiles("test")
class TaskManagerApplicationTests {

    @Test
    void contextLoads() {
    }
}
