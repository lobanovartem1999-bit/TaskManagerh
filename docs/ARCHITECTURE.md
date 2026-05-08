# Архитектура проекта

Этот файл объясняет, как запрос проходит через Spring Boot приложение.

## Общая схема

```text
HTTP запрос
    ↓
Controller
    ↓
Service
    ↓
Repository
    ↓
PostgreSQL
```

Ответ идет обратно тем же путем:

```text
PostgreSQL
    ↓
Repository
    ↓
Service
    ↓
Mapper
    ↓
DTO
    ↓
JSON ответ
```

## Controller

Контроллеры лежат в пакете:

```text
src/main/java/ru/study/taskmanager/controller
```

Контроллер отвечает за HTTP-уровень:

- какой URL слушаем;
- какой HTTP-метод используем;
- откуда берем параметры;
- какой DTO принимаем в body;
- какой статус ответа возвращаем.

Пример:

```java
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public TaskResponse create(@Valid @RequestBody TaskCreateRequest request) {
    return taskService.create(request);
}
```

Что здесь происходит:

- `@PostMapping` означает POST-запрос;
- `@RequestBody` говорит Spring прочитать JSON из тела запроса;
- `@Valid` запускает валидацию DTO;
- `TaskCreateRequest` содержит входящие поля;
- `TaskResponse` возвращается клиенту как JSON.

## Service

Сервисы лежат в пакете:

```text
src/main/java/ru/study/taskmanager/service
```

Сервис содержит бизнес-логику.

Пример из `TaskService`:

```java
User user = userService.getUserEntity(request.userId());
Category category = categoryService.getCategoryEntity(request.categoryId());
```

Перед созданием задачи сервис проверяет, что пользователь и категория реально существуют.
Если их нет, выбрасывается `ResourceNotFoundException`, а `GlobalExceptionHandler` превращает ошибку в JSON с HTTP 404.

## Repository

Репозитории лежат в пакете:

```text
src/main/java/ru/study/taskmanager/repository
```

`JpaRepository<Entity, IdType>` дает готовые методы:

- `findAll()`
- `findById(id)`
- `save(entity)`
- `delete(entity)`
- `existsById(id)`

Spring Data JPA также умеет строить запросы по имени метода:

```java
boolean existsByEmailIgnoreCase(String email);
```

Этот метод читается почти как английское предложение:

```text
exists by email ignore case
```

То есть: проверить, существует ли запись с таким email без учета регистра.

## Entity

Entity лежат в пакете:

```text
src/main/java/ru/study/taskmanager/model
```

Entity - это Java-класс, связанный с таблицей базы данных.

Пример:

```java
@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
```

Что важно:

- `@Entity` делает класс JPA-сущностью;
- `@Table(name = "tasks")` указывает таблицу;
- `@Id` помечает первичный ключ;
- `@GeneratedValue` говорит, что ID генерирует база.

## Связи между entity

В проекте есть связи:

```text
User 1 --- * Task
Category 1 --- * Task
```

Это значит:

- один пользователь может иметь много задач;
- одна категория может иметь много задач;
- одна задача принадлежит одному пользователю;
- одна задача принадлежит одной категории.

В Java это выглядит так:

```java
@ManyToOne(fetch = FetchType.LAZY, optional = false)
@JoinColumn(name = "user_id", nullable = false)
private User user;
```

`@JoinColumn(name = "user_id")` означает, что в таблице `tasks` есть колонка `user_id`.

## DTO

DTO лежат в пакете:

```text
src/main/java/ru/study/taskmanager/dto
```

В проекте есть три вида DTO:

- `CreateRequest` - что нужно передать при создании;
- `UpdateRequest` - что нужно передать при обновлении;
- `Response` - что API возвращает наружу.

Например:

```text
TaskCreateRequest -> входящий JSON для создания задачи
TaskUpdateRequest -> входящий JSON для обновления задачи
TaskResponse       -> исходящий JSON задачи
```

## Mapper

Mapper-классы лежат в пакете:

```text
src/main/java/ru/study/taskmanager/mapper
```

Они преобразуют entity в DTO.

Пример:

```java
public static UserResponse toResponse(User user) {
    return new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getCreatedAt(),
            user.getUpdatedAt()
    );
}
```

Такой подход помогает явно контролировать, какие поля попадают в API-ответ.

## Валидация

Валидация находится в DTO через аннотации:

```java
@NotBlank(message = "Название задачи обязательно")
@Size(max = 160, message = "Название задачи не должно быть длиннее 160 символов")
String title
```

Если клиент отправит пустое название задачи, контроллер даже не дойдет до сервиса.
Spring остановит запрос и вернет HTTP 400.

## Транзакции

В сервисах используется `@Transactional`.

```java
@Transactional
public TaskResponse create(TaskCreateRequest request) {
    ...
}
```

Транзакция нужна, чтобы операции с базой были целостными.
Если во время операции случится ошибка, изменения откатятся.

Для чтения используется:

```java
@Transactional(readOnly = true)
```

Это подсказка Spring/Hibernate: метод только читает данные.

## Ошибки

Ошибки обрабатывает:

```text
src/main/java/ru/study/taskmanager/exception/GlobalExceptionHandler.java
```

Примеры:

- `ResourceNotFoundException` -> HTTP 404;
- `ConflictException` -> HTTP 409;
- `BadRequestException` -> HTTP 400;
- ошибки валидации DTO -> HTTP 400.

## Swagger

Swagger подключен через зависимость:

```xml
<artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
```

Настройки находятся в:

```text
src/main/java/ru/study/taskmanager/config/OpenApiConfig.java
```

После запуска:

```text
http://localhost:8080/swagger-ui.html
```

## База данных

PostgreSQL поднимается через:

```text
docker-compose.yml
```

Схема создается через Flyway:

```text
src/main/resources/db/migration
```

Главная идея: структура базы хранится в SQL-файлах, а не создается случайно при старте приложения.
