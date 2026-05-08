# Task Manager API

Учебный backend-проект на Spring Boot: простой таск-менеджер без авторизации, с CRUD-операциями для пользователей, категорий и задач.

Проект специально написан подробно: комментарии в коде и документация на русском языке помогают разбирать Spring постепенно, без ощущения, что "все работает магией".

## Что уже есть

- REST API без UI.
- PostgreSQL в Docker.
- Flyway-миграции для создания таблиц и стартовых данных.
- CRUD для `User`, `Category`, `Task`.
- Получение задач по категории:
  - `GET /api/categories/{id}/tasks`
  - `GET /api/tasks?categoryId=1`
  - `GET /api/tasks?categorySlug=work`
  - `GET /api/tasks/by-category-slug/work`
- Swagger UI для просмотра и ручного вызова API.
- Единый JSON-формат ошибок.
- DTO, service layer, repository layer.
- Базовый smoke-test, который проверяет запуск Spring-контекста.

## Технологии

- Java 17+
- Spring Boot 3.4.5
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Flyway
- Springdoc OpenAPI / Swagger UI
- Maven Wrapper
- Docker Compose

## Быстрый запуск

### 1. Запустить PostgreSQL

```bash
docker compose up -d
```

База поднимется на `localhost:5432`.

Параметры подключения:

```text
database: task_manager_db
username: task_manager_user
password: task_manager_password
```

### 2. Запустить приложение

```bash
./mvnw spring-boot:run
```

При первом запуске wrapper скачает Maven в папку `.mvn`.

### 3. Открыть Swagger

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

## Проверка

```bash
./mvnw test
```

Тесты используют H2 в памяти, поэтому для `mvn test` Docker не нужен.

## Структура проекта

```text
src/main/java/ru/study/taskmanager
├── config          # настройки Swagger/OpenAPI
├── controller      # REST endpoints
├── dto             # классы входящих и исходящих JSON
├── exception       # обработка ошибок
├── mapper          # преобразование entity -> DTO
├── model           # JPA entity и enum
├── repository      # Spring Data JPA репозитории
└── service         # бизнес-логика
```

## Как читать проект

Лучший порядок изучения:

1. `model` - понять, какие таблицы и связи есть в базе.
2. `repository` - увидеть, как Spring Data JPA дает готовые методы работы с БД.
3. `dto` - понять, почему API не возвращает entity напрямую.
4. `mapper` - посмотреть, как entity превращается в JSON-ответ.
5. `service` - разобрать бизнес-правила.
6. `controller` - увидеть, как HTTP-запрос попадает в сервис.
7. `exception` - посмотреть, как ошибки становятся понятным JSON.
8. `resources/db/migration` - сравнить JPA entity с SQL-таблицами.

## Модель данных

### User

Пользователь пока не авторизуется, но нужен как владелец задач.

Основные поля:

- `id`
- `name`
- `email`
- `createdAt`
- `updatedAt`

Таблица называется `users`, потому что `user` является зарезервированным словом в PostgreSQL.

### Category

Категория группирует задачи: Дом, Работа, Учеба, Здоровье.

Основные поля:

- `id`
- `name`
- `slug`
- `description`
- `createdAt`
- `updatedAt`

`slug` нужен для удобных URL и фильтров: `work`, `home`, `education`.

### Task

Задача принадлежит одному пользователю и одной категории.

Основные поля:

- `id`
- `title`
- `description`
- `status`
- `priority`
- `dueDate`
- `user`
- `category`
- `createdAt`
- `updatedAt`

Статусы:

- `TODO` - к выполнению
- `IN_PROGRESS` - в работе
- `DONE` - готово

Приоритеты:

- `LOW` - низкий
- `MEDIUM` - средний
- `HIGH` - высокий

## Основные endpoints

### Users

| Метод | URL | Что делает |
| --- | --- | --- |
| `GET` | `/api/users` | Получить всех пользователей |
| `GET` | `/api/users/{id}` | Получить пользователя по ID |
| `POST` | `/api/users` | Создать пользователя |
| `PUT` | `/api/users/{id}` | Обновить пользователя |
| `DELETE` | `/api/users/{id}` | Удалить пользователя |

### Categories

| Метод | URL | Что делает |
| --- | --- | --- |
| `GET` | `/api/categories` | Получить все категории |
| `GET` | `/api/categories/{id}` | Получить категорию по ID |
| `GET` | `/api/categories/slug/{slug}` | Получить категорию по slug |
| `GET` | `/api/categories/{id}/tasks` | Получить задачи категории |
| `POST` | `/api/categories` | Создать категорию |
| `PUT` | `/api/categories/{id}` | Обновить категорию |
| `DELETE` | `/api/categories/{id}` | Удалить категорию |

### Tasks

| Метод | URL | Что делает |
| --- | --- | --- |
| `GET` | `/api/tasks` | Получить задачи |
| `GET` | `/api/tasks?categoryId=1` | Получить задачи по ID категории |
| `GET` | `/api/tasks?categorySlug=work` | Получить задачи по slug категории |
| `GET` | `/api/tasks?userId=1` | Получить задачи пользователя |
| `GET` | `/api/tasks/{id}` | Получить задачу по ID |
| `GET` | `/api/tasks/by-category-slug/{slug}` | Получить задачи по slug категории |
| `POST` | `/api/tasks` | Создать задачу |
| `PUT` | `/api/tasks/{id}` | Обновить задачу |
| `DELETE` | `/api/tasks/{id}` | Удалить задачу |

## Формат ошибки

Пример ошибки валидации:

```json
{
  "timestamp": "2026-05-08T07:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Запрос содержит некорректные поля",
  "path": "/api/users",
  "validationErrors": {
    "email": "Email должен быть корректным"
  }
}
```

## Важные учебные идеи

### Почему есть DTO

Entity описывает таблицу и внутреннюю модель приложения.
DTO описывает JSON, который API принимает или возвращает.

Если возвращать entity напрямую, можно случайно:

- показать лишние поля;
- получить бесконечную рекурсию из-за связей `User -> Task -> User`;
- привязать внешний API к внутренней структуре базы.

### Почему есть service layer

Контроллер должен быть тонким: принять HTTP-запрос и вернуть HTTP-ответ.
Бизнес-правила лучше держать в сервисе.

Например:

- нельзя создать пользователя с уже занятым email;
- нельзя удалить категорию, если в ней есть задачи;
- при создании задачи нужно проверить, что пользователь и категория существуют.

### Почему есть Flyway

Hibernate умеет создавать таблицы сам, но для реальных проектов лучше хранить схему в миграциях.

В этом проекте:

- `V1__create_tables.sql` создает таблицы;
- `V2__seed_initial_data.sql` добавляет стартовые данные.

`spring.jpa.hibernate.ddl-auto=validate` говорит Hibernate: "только проверь схему, не меняй ее сам".

## Что можно докрутить дальше

- Авторизация через Spring Security + JWT.
- PATCH endpoints для частичного обновления.
- Пагинация и сортировка.
- Поиск задач по тексту.
- Дедлайны и напоминания.
- Архивирование задач.
- Роли пользователей.
- Интеграционные тесты с Testcontainers и настоящим PostgreSQL.

## Дополнительная документация

- [Архитектура проекта](docs/ARCHITECTURE.md)
- [Примеры API-запросов](docs/API_EXAMPLES.md)
