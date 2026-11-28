# Study Platform

Учебная платформа на Spring Boot + JPA + PostgreSQL. Управление курсами, модулями, уроками, заданиями, тестами и студентами.

## Стек

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA / Hibernate 6
- PostgreSQL 16
- Maven
- Swagger
- Docker


## Структура проекта

```
src/main/java/com/example/studyplatform/
├── config/          # OpenApiConfig
├── constant/        # Константы проекта
├── controller/      # REST-контроллеры
├── dto/             # Request/Response DTO
├── entity/          # JPA-сущности
├── exception/       # Кастомные ошибки и обработчик ошибок
├── mapper/          # Мапперы entity-DTO
├── repository/      # Spring Data JPA репозитории
├── service/         # Сервисы
└── bootstrap/       # Иниициализация данных
```

## Модель данных

15 сущностей. Все связи - `LAZY`. Каскады - только по «содержательной» ветке.

| Сущность | Связи |
|---|---|
| User | 1-1 Profile, 1-M coursesTaught/enrollments/submissions/quizSubmissions/reviews |
| Profile | 1-1 User |
| Category | 1-M Course |
| Tag | M-M Course |
| Course | M-1 Category/Teacher, M-M Tag, 1-M Module/Enrollment/Review |
| Module | M-1 Course, 1-M Lesson, 1-1 Quiz |
| Lesson | M-1 Module, 1-M Assignment |
| Assignment | M-1 Lesson, 1-M Submission |
| Submission | M-1 Assignment/Student |
| Enrollment | M-1 Student/Course |
| CourseReview | M-1 Course/Student |
| Quiz | 1-1 Module, 1-M Question/QuizSubmission |
| Question | M-1 Quiz, 1-M AnswerOption |
| AnswerOption | M-1 Question |
| QuizSubmission | M-1 Quiz/Student |

## Запуск

### 1. PostgreSQL через Docker

```bash
docker compose up -d postgres
```

### 2. Приложение

```bash
./mvnw spring-boot:run
```
Приложение: http://localhost:8080

### ИЛИ через Docker

```bash
docker compose up -d --build
```
Если запускаете впервые - с флагом --build, далее (если код не менялся) - можно без него

## REST API

Swagger UI: http://localhost:8080/swagger-ui.html

> 💡 Если Вы пользуетесь Intellij IDEA - в корне проекта есть [файл с запросами](test-example.http), которые можно запустить прямо в IDE. В данном файле можно наглядно изучить примеры вызовов запросов (для вызова с помощью других инструментов)

По ТЗ надо было реализовать все CRUD-операции по каждой сущности, поэтому эндпоинтов очень много.

| Контроллер | Endpoints |
|---|---|
| Users | POST/GET /api/users, GET/PUT /api/users/{id}, GET/POST/PUT/DELETE /api/users/{id}/profile |
| Categories | POST/GET /api/categories, GET/PUT/DELETE /api/categories/{id} |
| Tags | POST/GET /api/tags, GET/PUT/DELETE /api/tags/{id} |
| Courses | POST/GET /api/courses (+ фильтры), GET/PUT/DELETE /api/courses/{id}, GET /api/courses/{id}/full |
| Modules | POST/GET /api/modules, GET/PUT/DELETE /api/modules/{id} |
| Lessons | POST/GET /api/lessons, GET/PUT/DELETE /api/lessons/{id} |
| Enrollments | POST/GET /api/enrollments, GET/PUT/DELETE /api/enrollments/{id}, PUT /api/enrollments/{id}/status |
| Assignments | POST/GET /api/assignments, GET/PUT/DELETE /api/assignments/{id}, POST /api/assignments/{id}/submit, GET /api/assignments/{id}/submissions |
| Submissions | GET /api/submissions/{id}, PUT /api/submissions/{id}/grade, GET /api/submissions?studentId= |
| Quizzes | POST/GET /api/quizzes, GET/PUT/DELETE /api/quizzes/{id}, GET /api/quizzes/{id}/full, POST /api/quizzes/{id}/take, GET /api/quizzes/{id}/results, GET /api/quiz-results?studentId= |
| Questions | POST /api/questions, GET /api/quizzes/{id}/questions, DELETE /api/questions/{id} |
| AnswerOptions | POST /api/options, GET /api/questions/{id}/options, DELETE /api/options/{id} |
| CourseReviews | POST/GET /api/courses/{id}/reviews, GET /api/reviews?studentId=, DELETE /api/reviews/{id} |


## Lazy loading

Все коллекции и @ManyToOne/@OneToOne - LAZY. Это соответствует ТЗ и демонстрирует типичную проблему Hibernate.

### Проблема

При загрузке Course вне транзакции обращение к course.getModules() бросает LazyInitializationException:

Course loaded = courseRepository.findById(id).orElseThrow();
loaded.getModules().size(); // LazyInitializationException

Тест: LazyLoadingProblemTest.

### Решение

Сервис CourseService.findFullById триггерит lazy-загрузку внутри @Transactional:

@Transactional(readOnly = true)
public Course findFullById(Long id) {
Course course = courseRepository.findById(id).orElseThrow();
course.getModules().forEach(m -> m.getLessons().size());
return course;
}

Тест: LazyLoadingFixedTest.

## Тесты

```
./mvnw test
```

На данный момент покрытие такое:
- LazyLoadingProblemTest - демонстрация LazyInitializationException
- LazyLoadingFixedTest - фикс через @Transactional в сервисе
- UserCrudTest, CourseCrudTest - CRUD ключевых сущностей
- EnrollmentServiceTest, SubmissionServiceTest, QuizSubmissionServiceTest - бизнес-логика
