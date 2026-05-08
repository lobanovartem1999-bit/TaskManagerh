-- Стартовые данные для удобной проверки API после первого запуска.

INSERT INTO users (name, email)
VALUES
    ('Иван Петров', 'ivan.petrov@example.com'),
    ('Анна Смирнова', 'anna.smirnova@example.com')
ON CONFLICT (email) DO NOTHING;

INSERT INTO categories (name, slug, description)
VALUES
    ('Дом', 'home', 'Домашние дела и бытовые задачи'),
    ('Работа', 'work', 'Рабочие задачи и проекты'),
    ('Учеба', 'education', 'Курсы, книги, домашние задания'),
    ('Здоровье', 'health', 'Спорт, врачи и полезные привычки')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO tasks (title, description, status, priority, due_date, user_id, category_id)
SELECT
    'Купить продукты',
    'Молоко, хлеб, овощи',
    'TODO',
    'MEDIUM',
    CURRENT_DATE + 2,
    users.id,
    categories.id
FROM users, categories
WHERE users.email = 'ivan.petrov@example.com'
  AND categories.slug = 'home'
ON CONFLICT DO NOTHING;

INSERT INTO tasks (title, description, status, priority, due_date, user_id, category_id)
SELECT
    'Разобрать Spring Data JPA',
    'Понять entity, repository, service и transaction',
    'IN_PROGRESS',
    'HIGH',
    CURRENT_DATE + 7,
    users.id,
    categories.id
FROM users, categories
WHERE users.email = 'anna.smirnova@example.com'
  AND categories.slug = 'education'
ON CONFLICT DO NOTHING;
