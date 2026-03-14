# 📝 Task Service — Clean Architecture + Spring Boot

Microservicio de gestión de tareas construido con **Spring Boot** aplicando los principios de **Clean Architecture**. Proyecto de práctica para el curso de desarrollo backend con Java.

---

## 🧱 Arquitectura

Este proyecto sigue los principios de **Clean Architecture** de Robert C. Martin, separando el código en capas con responsabilidades bien definidas:

```
HTTP Request
     ↓
[infrastructure] TaskController     ← recibe y responde peticiones HTTP
     ↓
[application]   Use Cases           ← lógica y reglas de negocio
     ↓
[infrastructure] TaskRepository     ← acceso a base de datos
     ↓
Base de Datos H2 (en memoria)
```

### Estructura de carpetas

```
src/main/java/co/edu/univalle/taskservice/
├── domain/
│   └── Task.java                        # Entidad de negocio
├── application/
│   └── usecase/
│       ├── CreateTaskUseCase.java
│       ├── GetAllTasksUseCase.java
│       ├── CompleteTaskUseCase.java
│       └── DeleteTaskUseCase.java
└── infrastructure/
    ├── repository/
    │   └── TaskRepository.java
    └── controller/
        └── TaskController.java
```

---

## 🚀 Tecnologías utilizadas

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 17+ | Lenguaje principal |
| Spring Boot | 3.x | Framework base |
| Spring Data JPA | — | Capa de persistencia |
| H2 Database | — | Base de datos en memoria |
| Lombok | — | Reducción de boilerplate |
| Maven | — | Gestión de dependencias |

---

## ▶️ Cómo ejecutar el proyecto

### Prerrequisitos

- Java 17 o superior
- IntelliJ IDEA (recomendado)
- Maven

### Pasos

```bash
# 1. Clonar el repositorio
git clone https://github.com/tu-usuario/task-service.git

# 2. Entrar al directorio
cd task-service

# 3. Ejecutar con Maven
./mvnw spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8081`

> Puedes ver la base de datos H2 en: `http://localhost:8081/h2-console`

---

## 📡 Endpoints disponibles

| Método | Ruta | Descripción |
|---|---|---|
| `POST` | `/api/tasks` | Crear una nueva tarea |
| `GET` | `/api/tasks` | Listar todas las tareas |
| `PATCH` | `/api/tasks/{id}/completar` | Marcar tarea como completada |
| `DELETE` | `/api/tasks/{id}` | Eliminar una tarea |

### Ejemplos de uso

**Crear tarea**
```http
POST http://localhost:8081/api/tasks
Content-Type: application/json

{
  "titulo": "Estudiar Clean Architecture",
  "descripcion": "Revisar los principios de Robert C. Martin"
}
```

**Listar tareas**
```http
GET http://localhost:8081/api/tasks
```

**Completar tarea**
```http
PATCH http://localhost:8081/api/tasks/1/completar
```

**Eliminar tarea**
```http
DELETE http://localhost:8081/api/tasks/1
```

---

## 💡 Conceptos aplicados

- **Clean Architecture** — separación en capas domain / application / infrastructure
- **Use Cases** — cada acción del negocio es una clase independiente con responsabilidad única
- **Inyección de Dependencias** — Spring gestiona y conecta los beans automáticamente
- **Spring Data JPA** — operaciones CRUD sin implementación manual
- **Principio SOLID** — especialmente Single Responsibility y Dependency Inversion

---

## 📚 Contexto académico

> Proyecto desarrollado como ejercicio práctico en el curso de desarrollo  
> **Universidad del Valle**
