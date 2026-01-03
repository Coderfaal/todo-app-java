# Todo Application

A Spring Boot REST API application for managing todo items.

## Technology Stack

- Java 17
- Spring Boot 3.2.0
- Spring Web
- Spring Data JPA
- H2 Database (in-memory)

## Project Structure

```
src/main/java/com/example/todo/
├── TodoApplication.java          # Main Spring Boot application
├── controller/
│   └── TodoController.java       # REST API endpoints
├── service/
│   └── TodoService.java          # Business logic
├── repository/
│   └── TodoRepository.java       # Data access layer
└── entity/
    └── Todo.java                 # Todo entity model
```

## API Endpoints

- `POST /todos` - Create a new todo
- `GET /todos` - Get all todos
- `GET /todos/{id}` - Get a todo by ID
- `PUT /todos/{id}` - Update a todo
- `DELETE /todos/{id}` - Delete a todo

## Running the Application

1. Make sure you have Java 17 and Maven installed
2. Navigate to the project directory
3. Run: `mvn spring-boot:run`
4. The application will start on `http://localhost:8080`
5. H2 Console is available at `http://localhost:8080/h2-console`

## Example API Usage

### Create a Todo
```bash
curl -X POST http://localhost:8080/todos \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete project",
    "description": "Finish the todo application",
    "completed": false
  }'
```

### Get All Todos
```bash
curl http://localhost:8080/todos
```

### Get Todo by ID
```bash
curl http://localhost:8080/todos/1
```

### Update a Todo
```bash
curl -X PUT http://localhost:8080/todos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated title",
    "description": "Updated description",
    "completed": true
  }'
```

### Delete a Todo
```bash
curl -X DELETE http://localhost:8080/todos/1
```

