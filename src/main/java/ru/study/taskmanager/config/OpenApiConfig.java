package ru.study.taskmanager.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Настройки OpenAPI/Swagger.
 *
 * После запуска приложения документация будет доступна по адресу:
 * http://localhost:8080/swagger-ui.html
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskManagerOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Task Manager API")
                        .version("1.0.0")
                        .description("""
                                Учебный REST API таск-менеджера на Spring Boot.
                                Есть CRUD для пользователей, категорий и задач.
                                Авторизация пока не подключена.
                                """)
                        .contact(new Contact()
                                .name("Учебный проект")))
                .servers(List.of(new Server()
                        .url("http://localhost:8080")
                        .description("Локальный запуск")));
    }
}
