# Learning Platform — итоговый проект ORM-фреймворки для Java

Учебная веб-платформа для управления курсами, пользователями, заданиями и викторинами. Java 21, Spring Boot 3.4.5, Spring Data JPA, Hibernate, PostgreSQL 16, Maven, Swagger UI, Testcontainers, JUnit 5, JaCoCo, Checkstyle. Frontend: HTML, CSS, JavaScript без отдельной сборки.

## Быстрый запуск (Windows PowerShell)

Установите Git и Docker Desktop с Linux containers. Откройте терминал в папке проекта:

```powershell
Copy-Item .env.example .env
# При необходимости измените DB_PASSWORD в .env
 docker compose up --build -d
 docker compose logs -f app
```

Откройте http://localhost:8080 — интерфейс платформы; http://localhost:8080/swagger-ui/index.html — интерактивная документация API; http://localhost:8080/v3/api-docs — OpenAPI JSON. При конфликте портов измените APP_PORT или DB_PORT в .env. Остановка: `docker compose down`. Для полного сброса учебной базы: `docker compose down -v` (удаляет данные).

## Запуск без контейнера приложения

Требуются JDK 21, Maven 3.9+, Docker Desktop для PostgreSQL и тестов. Maven самостоятельно скачивает зависимости из pom.xml.

```powershell
Copy-Item .env.example .env
 docker compose up -d db
$env:DB_URL='jdbc:postgresql://localhost:5432/learning'
$env:DB_USER='learning'
$env:DB_PASSWORD='replace-with-your-local-password' # тот же пароль, что в .env
$env:SPRING_PROFILES_ACTIVE='dev'
mvn spring-boot:run
```

Профиль dev использует PostgreSQL и Hibernate ddl-auto=update. Профиль test использует отдельную БД PostgreSQL в Testcontainers. Переменные DB_URL, DB_USER, DB_PASSWORD, SHOW_SQL, SEED_DEMO, PORT управляют конфигурацией приложения. .env не коммитится. Демо-заполнение включено по умолчанию в dev и выполняется при пустой таблице пользователей.

## Архитектура и модули

- `model`: 18 JPA-сущностей, идентификаторы, ограничения и связи; BaseEntity — mapped superclass, Role — enum.
- `repository`: 18 Spring Data JPA репозиториев.
- `service`: транзакционная бизнес-логика, CRUD, проверки ролей и связей, расчёт результатов, загрузка дерева курса.
- `dto`: входные и выходные DTO, Jakarta Validation, исключение циклической сериализации сущностей.
- `controller`: REST API, HTTP-статусы и централизованная обработка ошибок.
- `config`: демонстрационные данные и веб-конфигурация.
- `resources/static`: демонстрационный браузерный интерфейс.
- `src/test`: интеграционные и модульные тесты.
- `.github/workflows/ci.yml`: автоматическая сборка, тесты, Checkstyle, отчёты, Docker build и smoke test.

## Модель данных

```mermaid
erDiagram
 USER_ACCOUNT ||--o| USER_PROFILE : profile
 USER_ACCOUNT ||--o{ COURSE : teaches
 CATEGORY ||--o{ COURSE : classifies
 COURSE }o--o{ TAG : tags
 COURSE ||--o{ COURSE_MODULE : contains
 COURSE_MODULE ||--o{ LESSON : contains
 LESSON ||--o{ MATERIAL : contains
 LESSON ||--o{ ASSIGNMENT : contains
 USER_ACCOUNT ||--o{ ENROLLMENT : enrolls
 COURSE ||--o{ ENROLLMENT : enrolls
 ASSIGNMENT ||--o{ SUBMISSION : receives
 USER_ACCOUNT ||--o{ SUBMISSION : submits
 LESSON ||--o{ QUIZ : contains
 QUIZ ||--o{ QUESTION : contains
 QUESTION ||--o{ ANSWER_OPTION : contains
 QUIZ ||--o{ QUIZ_SUBMISSION : attempts
 USER_ACCOUNT ||--o{ QUIZ_SUBMISSION : attempts
 QUIZ_SUBMISSION ||--o{ QUIZ_ANSWER : contains
 QUESTION ||--o{ QUIZ_ANSWER : answers
 ANSWER_OPTION ||--o{ QUIZ_ANSWER : selected
 USER_ACCOUNT ||--o{ LESSON_PROGRESS : completes
 LESSON ||--o{ LESSON_PROGRESS : tracks
 USER_ACCOUNT ||--o{ COURSE_REVIEW : writes
 COURSE ||--o{ COURSE_REVIEW : receives
```

Enrollment реализует M:N через промежуточную сущность, Course/Tag — прямую M:N, UserAccount/UserProfile — 1:1, Course/Module/Lesson — 1:N. Уникальные ограничения предотвращают дублирование учебных записей. LAZY-загрузка, транзакции и DTO отделяют persistence от API.

## REST API

Базовый путь `/api`. Стандартный CRUD: GET коллекции, GET `/{id}`, POST коллекции, PUT `/{id}`, DELETE `/{id}`. Поддерживается для `users`, `profiles`, `categories`, `tags`, `courses`, `modules`, `lessons`, `materials`, `assignments`, `quizzes`, `questions`, `options`. Список курсов поддерживает параметры `page` и `size`. Полные схемы запросов доступны в Swagger.

| Метод | Путь | Назначение |
|---|---|---|
| GET | /courses/{id}/tree | Структура курса |
| POST, GET | /enrollments | Запись и список записей |
| GET, DELETE | /enrollments/{id} | Просмотр и отписка |
| GET | /users/{id}/courses | Курсы студента |
| GET | /courses/{id}/students | Студенты курса |
| POST, GET | /submissions | Отправка и список решений (фильтры assignmentId, studentId) |
| GET, DELETE | /submissions/{id} | Просмотр и удаление решения |
| PUT | /submissions/{id}/grade | Оценка преподавателем |
| GET | /quizzes/{id}/take | Вопросы без правильных ответов |
| POST | /quizzes/{id}/attempts | Отправка ответов и расчёт оценки |
| GET | /quiz-submissions | Результаты (фильтры quizId, studentId) |
| GET, DELETE | /quiz-submissions/{id} | Просмотр результата и удаление |
| POST, GET | /progress | Отметка урока и список прогресса |
| GET, DELETE | /progress/{id} | Просмотр и удаление отметки |
| POST, GET | /reviews | Создание и список отзывов |
| GET, PUT, DELETE | /reviews/{id} | Просмотр, изменение, удаление отзыва |

Примеры JSON (идентификаторы уточните через GET):

- POST `/api/enrollments`: `{"studentId":2,"courseId":1}`
- POST `/api/submissions`: `{"assignmentId":1,"studentId":2,"content":"Моё решение"}`
- PUT `/api/submissions/1/grade`: `{"teacherId":1,"score":90,"feedback":"Хорошая работа"}`
- POST `/api/quizzes/1/attempts`: `{"studentId":2,"answers":[{"questionId":1,"optionId":1},{"questionId":2,"optionId":3}]}`

Успешное создание: 201, чтение/обновление: 200, удаление: 204. Некорректные данные: 400, отсутствующий объект: 404, конфликт уникальности/связей: 409. Бизнес-ошибки обрабатываются централизованно.

## Демонстрация преподавателю

В интерфейсе или Swagger просмотрите готовый курс, его дерево, преподавателя и двух студентов. Первый студент уже имеет оценённое решение, результат теста, прогресс и отзыв. Используйте второго студента для новой попытки теста и отправки задания. Повторите отправку для проверки конфликта. Создайте новую категорию, курс, модуль, урок, материал, задание и тест; проверьте обновление и удаление. Покажите списки записанных студентов и курсов, отписку, ошибки при неверных идентификаторах.

## Тесты и проверка качества

При запущенном Docker Desktop:

```powershell
mvn clean verify
```

Интеграционные тесты запускают PostgreSQL в Testcontainers, используют Spring Boot и MockMvc. Unit-тесты проверяют расчёт баллов викторины. Отчёты: `target/surefire-reports/`, `target/site/jacoco/index.html`. Отдельный запуск: `mvn -Dtest=QuizScoringTest test` или `mvn -Dtest=PlatformIntegrationTest test`. Проверка стиля: `mvn checkstyle:check`. CI запускается на push и pull request. Фактический статус выполнения необходимо подтвердить локально или в GitHub Actions: в среде подготовки проекта Maven/Docker не были доступны.

## Ограничения учебной реализации

Роли проверяются в бизнес-логике, но полноценная аутентификация и авторизация отсутствуют. Не публикуйте работающий сервер в открытом интернете. Для production необходимы Spring Security, миграции схемы, защищённое управление секретами и политика доступа. GitHub-репозиторий создаётся пользователем самостоятельно.

## Публикация на GitHub

Создайте пустой репозиторий learning-platform без автоматически добавляемого README. В папке проекта:

```powershell
git init
git add .
git commit -m "Implement ORM learning platform"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/learning-platform.git
git push -u origin main
```

Откройте Actions и убедитесь, что CI завершился успешно. Перед сдачей проверьте локальную демонстрацию и приложите ссылку на репозиторий.
