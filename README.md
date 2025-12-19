# Безопасное веб-приложение API

Безопасное REST API приложение на Spring Boot с JWT аутентификацией, базой данных PostgreSQL и защитой от распространенных уязвимостей безопасности.

## Возможности

- **JWT аутентификация**: Безопасная аутентификация с помощью
- **Хеширование паролей**: Шифрование паролей с помощью BCrypt
- **Защита от SQL-инъекций**: Параметризованные запросы через Spring Data JPA
- **Защита от XSS**: Санитизация всех пользовательских данных
- **База данных PostgreSQL**: Постоянное хранение данных

## API Endpoints

### 1. POST /auth/login
Аутентифицирует пользователя и возвращает JWT токен.

**Тело запроса:**
```json
{
  "username": "user123",
  "password": "password123"
}
```

**Ответ:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "user123"
}
```

### 2. GET /api/data
Возвращает список пользователей. Требуется аутентификация.

**Заголовки:**
```
Authorization: Bearer <token>
```

**Ответ:**
```json
{
  "message": "List of users retrieved successfully",
  "users": [
    {
      "id": 1,
      "username": "user123",
      "email": "user@example.com",
      "fullName": "John Doe"
    }
  ],
  "totalCount": 1
}
```

### 3. GET /users/{id}
Возвращает конкретного пользователя по ID. Требуется аутентификация.

**Заголовки:**
```
Authorization: Bearer <token>
```

**Ответ:**
```json
{
  "id": 1,
  "username": "user123",
  "email": "user@example.com",
  "fullName": "John Doe"
}
```

## Функции безопасности

### Защита от SQL-инъекций
- Все запросы к базе данных используют Spring Data JPA
- Отсутствует конкатенация строк для SQL запросов
- Подготовленные выражения (prepared statements) используются автоматически

### Защита от XSS
- Все пользовательские данные санитизируются с помощью Apache Commons Text
- HTML сущности экранируются в ответах
- JSON ответы санитизируются

### Безопасность аутентификации
- Пароли хешируются с использованием BCrypt
- JWT токены используются для stateless аутентификации
- Токены истекают через 24 часа (настраивается)
- Защищенные endpoints требуют валидный JWT токен

## Инструкции по настройке

### Предварительные требования
- Java 17 или выше
- Maven 3.6+
- PostgreSQL 12+

### Настройка базы данных
1. Создайте базу данных PostgreSQL:
```sql
CREATE DATABASE infosec_db;
```
Или используйте образ контейнера:
```bash
docker-compose up
```

2. Обновите `src/main/resources/application.properties` вашими учетными данными базы данных:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/infosec_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Запуск приложения
1. Соберите проект:
```bash
mvn clean install
```

2. Запустите приложение:
```bash
mvn spring-boot:run
```

API будет доступно по адресу `http://localhost:8080`

## Тестирование API

### 1. Создайте тестового пользователя в БД

### 2. Войдите, чтобы получить токен:
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"testpass"}'
```

### 3. Используйте токен для доступа к защищенным endpoints:
```bash
curl -X GET http://localhost:8080/api/data \
  -H "Authorization: Bearer <oken>"
```

```bash
curl -X GET http://localhost:8080/users/1 \
  -H "Authorization: Bearer <token>"
```

## Конфигурация

Основные параметры конфигурации в `application.properties`:
- `spring.datasource.url`: URL Базы данных
- `spring.datasource.username`: Имя пользователя для БД
- `spring.datasource.password`: Пароль для БД

- `jwt.secret`: Секретный ключ для подписи JWT (перед началом работы нужно заменить его на длинную строку.)
- `jwt.expiration`: Время истечения токена в миллисекундах (по умолчанию: 86400000 = 24 часа)


## Реализованные практики безопасности

1. Защита от SQL-инъекций с помощью ORM
2. Санитизация входных данных (защита от XSS)
3. Хеширование паролей с помощью BCrypt
4. Аутентификация на основе JWT токенов
5. Защищенные endpoints требуют аутентификации - middleware JwtAuthenticationFilter

## Скриншоты отчетов SAST/SCA из раздела "Actions"
![отчёт](images/dep-check.png)
![отчёт](images/reports.png)