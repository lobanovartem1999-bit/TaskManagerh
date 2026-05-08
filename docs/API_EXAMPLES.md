# Примеры API-запросов

Перед выполнением примеров запусти базу и приложение:

```bash
docker compose up -d
./mvnw spring-boot:run
```

Базовый URL:

```text
http://localhost:8080
```

## Пользователи

### Получить всех пользователей

```bash
curl http://localhost:8080/api/users
```

### Создать пользователя

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Мария Орлова",
    "email": "maria.orlova@example.com"
  }'
```

### Получить пользователя по ID

```bash
curl http://localhost:8080/api/users/1
```

### Обновить пользователя

```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Иван Иванов",
    "email": "ivan.ivanov@example.com"
  }'
```

### Удалить пользователя

Пользователь не удалится, если у него есть задачи.

```bash
curl -X DELETE http://localhost:8080/api/users/1
```

## Категории

### Получить все категории

```bash
curl http://localhost:8080/api/categories
```

### Создать категорию

```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Финансы",
    "slug": "finance",
    "description": "Бюджет, счета и финансовые задачи"
  }'
```

### Получить категорию по slug

```bash
curl http://localhost:8080/api/categories/slug/work
```

### Получить задачи категории по ID

```bash
curl http://localhost:8080/api/categories/1/tasks
```

### Обновить категорию

```bash
curl -X PUT http://localhost:8080/api/categories/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Дом",
    "slug": "home",
    "description": "Домашние дела, покупки и бытовые задачи"
  }'
```

### Удалить категорию

Категория не удалится, если в ней есть задачи.

```bash
curl -X DELETE http://localhost:8080/api/categories/1
```

## Задачи

### Получить все задачи

```bash
curl http://localhost:8080/api/tasks
```

### Получить задачи по ID категории

```bash
curl "http://localhost:8080/api/tasks?categoryId=1"
```

### Получить задачи по slug категории

```bash
curl "http://localhost:8080/api/tasks?categorySlug=work"
```

Альтернативный endpoint:

```bash
curl http://localhost:8080/api/tasks/by-category-slug/work
```

### Получить задачи пользователя

```bash
curl "http://localhost:8080/api/tasks?userId=1"
```

### Создать задачу

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Прочитать главу про JPA",
    "description": "Разобрать Entity, Repository и связи ManyToOne",
    "status": "TODO",
    "priority": "HIGH",
    "dueDate": "2026-05-20",
    "userId": 1,
    "categoryId": 3
  }'
```

`status` и `priority` можно не передавать при создании.
Тогда будут значения по умолчанию:

```text
status: TODO
priority: MEDIUM
```

### Получить задачу по ID

```bash
curl http://localhost:8080/api/tasks/1
```

### Обновить задачу

```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Купить продукты",
    "description": "Молоко, хлеб, овощи, крупы",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "dueDate": "2026-05-21",
    "userId": 1,
    "categoryId": 1
  }'
```

### Удалить задачу

```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

## Пример ошибки валидации

Запрос:

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "",
    "email": "not-email"
  }'
```

Ответ будет примерно таким:

```json
{
  "timestamp": "2026-05-08T07:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Запрос содержит некорректные поля",
  "path": "/api/users",
  "validationErrors": {
    "name": "Имя пользователя обязательно",
    "email": "Email должен быть корректным"
  }
}
```

## Enum значения

### TaskStatus

```text
TODO
IN_PROGRESS
DONE
```

### TaskPriority

```text
LOW
MEDIUM
HIGH
```
