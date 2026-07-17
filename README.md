# Task Management API

A simplified Task Management backend built with Java 21 and Spring Boot,
following Domain-Driven Design, per the offline coding challenge brief.

## Prerequisites

- JDK 21+
- Maven 3.9+ (or use the included `mvnw` wrapper if you add one; plain `mvn`
  works fine too)

No database is required - task data lives in an in-memory, thread-safe store
that is reset every time the application restarts.

## Running

```bash
cd task-management-api
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

## Building a jar

```bash
mvn clean package
java -jar target/task-management-api-1.0.0.jar
```

## Architecture (DDD layering)

```
com.freo.taskmanagement
├── domain/                 Task aggregate, TaskStatus, TaskRepository port,
│                            PageResult value object, domain exceptions.
│                            No framework dependencies.
├── application/             TaskService (use cases) + TaskServiceImpl,
│                            command DTOs decoupled from HTTP.
├── infrastructure/
│   └── persistence/         InMemoryTaskRepository - the only concrete
│                            implementation of the TaskRepository port.
└── interfaces/
    └── web/                 TaskController, request/response DTOs,
                              TaskMapper, GlobalExceptionHandler.
```

- The `Task` entity owns its own invariants (title not blank, due date
  present and not in the past) so it cannot exist in an invalid state
  regardless of which layer constructs or mutates it.
- `TaskRepository` is an interface in the domain layer; `TaskServiceImpl`
  depends only on that interface, never on `InMemoryTaskRepository`
  directly, so the storage backend could be swapped for a real database
  without touching business logic.
- JSON fields use snake_case (`due_date`) to match the challenge spec, via
  `spring.jackson.property-naming-strategy: SNAKE_CASE` in
  `application.yml` - no per-field annotations required.

## API

All request/response bodies are JSON. `due_date` is an ISO-8601 date
(`YYYY-MM-DD`).

### Create a task

```
POST /tasks
```

```json
{
  "title": "Write report",
  "description": "Quarterly report",
  "status": "PENDING",
  "due_date": "2026-08-01"
}
```

- `title` and `due_date` are required.
- `due_date` must be today or in the future (bonus requirement).
- `status` defaults to `PENDING` when omitted; valid values are `PENDING`,
  `IN_PROGRESS`, `DONE`.
- Returns `201 Created` with the created task (including generated `id`), or
  `400 Bad Request` on validation failure.

```bash
curl -X POST http://localhost:8080/tasks \
  -H 'Content-Type: application/json' \
  -d '{"title":"Write report","due_date":"2026-08-01"}'
```

### Get a task

```
GET /tasks/{id}
```

Returns `200 OK` with the task, or `404 Not Found` if it doesn't exist.

```bash
curl http://localhost:8080/tasks/{id}
```

### Update a task

```
PUT /tasks/{id}
```

Body fields are all optional - only the fields present are changed:

```json
{ "status": "DONE" }
```

Returns `200 OK` with the updated task, or `404 Not Found` if it doesn't
exist. `400 Bad Request` if a supplied field is invalid (e.g. blank title,
past due date).

```bash
curl -X PUT http://localhost:8080/tasks/{id} \
  -H 'Content-Type: application/json' \
  -d '{"status":"DONE"}'
```

### Delete a task

```
DELETE /tasks/{id}
```

Returns `204 No Content` on success, or `404 Not Found` if it doesn't exist.

```bash
curl -i -X DELETE http://localhost:8080/tasks/{id}
```

### List tasks (with bonus pagination & filtering)

```
GET /tasks?status=PENDING&page=0&size=10
```

- All query parameters are optional. With no parameters, the response
  contains every task, sorted by `due_date` ascending.
- `status` filters by `PENDING`, `IN_PROGRESS`, or `DONE`.
- `page` (default `0`) and `size` (default effectively "all") page the
  results.

```json
{
  "content": [
    { "id": "...", "title": "Write report", "description": "Quarterly report", "status": "PENDING", "due_date": "2026-08-01" }
  ],
  "page": 0,
  "size": 10,
  "total_elements": 1,
  "total_pages": 1
}
```

```bash
curl 'http://localhost:8080/tasks?status=PENDING&page=0&size=10'
```

### Errors

Errors are returned as JSON:

```json
{ "error": "Task not found with id: abc-123", "details": [], "timestamp": "2026-07-17T12:00:00Z" }
```

Validation failures include per-field details in `details`.
