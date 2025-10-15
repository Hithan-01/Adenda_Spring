# Agenda API - Spring Boot REST API

API REST para gestión de agenda de contactos desarrollada con Spring Boot 3.5.6, JPA/Hibernate y MySQL.

## Requisitos Previos

- Java 17 o superior
- Maven 3.6+
- MySQL 8.0+
- Base de datos `agenda_db` creada con la tabla `personas`

## Estructura del Proyecto

```
src/
└── main/
    ├── java/
    │   └── com/agenda/api/
    │       ├── AgendaApiApplication.java (clase principal)
    │       ├── model/
    │       │   └── Persona.java
    │       ├── repository/
    │       │   └── PersonaRepository.java
    │       └── controller/
    │           └── PersonaController.java
    └── resources/
        └── application.properties
```

## Configuración

### 1. Base de Datos

Asegúrate de tener la base de datos y la tabla creadas:

```sql
CREATE DATABASE IF NOT EXISTS agenda_db;

USE agenda_db;

CREATE TABLE IF NOT EXISTS personas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    direccion TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### 2. Configuración de Credenciales

Si tus credenciales de MySQL son diferentes, modifica el archivo `application.properties`:

```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

## Instalación y Ejecución

### Opción 1: Usando Maven Wrapper (Recomendado)

```bash
# En macOS/Linux
./mvnw clean install
./mvnw spring-boot:run

# En Windows
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

### Opción 2: Usando Maven instalado

```bash
mvn clean install
mvn spring-boot:run
```

La aplicación se ejecutará en: `http://localhost:8080`

## Endpoints de la API

### Base URL
```
http://localhost:8080/api/personas
```

### 1. Listar todas las personas
```http
GET /api/personas
```

**Respuesta exitosa (200 OK):**
```json
[
  {
    "id": 1,
    "nombre": "Juan",
    "apellido": "Perez",
    "email": "juan@email.com",
    "telefono": "+123456",
    "direccion": "Calle 123",
    "createdAt": "2024-10-15T10:30:00",
    "updatedAt": "2024-10-15T10:30:00"
  }
]
```

### 2. Obtener persona por ID
```http
GET /api/personas/{id}
```

**Respuesta exitosa (200 OK):**
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Perez",
  "email": "juan@email.com",
  "telefono": "+123456",
  "direccion": "Calle 123",
  "createdAt": "2024-10-15T10:30:00",
  "updatedAt": "2024-10-15T10:30:00"
}
```

**Error (404 Not Found):**
```json
{
  "mensaje": "Persona no encontrada con id: 999"
}
```

### 3. Crear persona
```http
POST /api/personas
Content-Type: application/json

{
  "nombre": "Juan",
  "apellido": "Perez",
  "email": "juan@email.com",
  "telefono": "+123456",
  "direccion": "Calle 123"
}
```

**Respuesta exitosa (201 Created):**
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Perez",
  "email": "juan@email.com",
  "telefono": "+123456",
  "direccion": "Calle 123",
  "createdAt": "2024-10-15T10:30:00",
  "updatedAt": "2024-10-15T10:30:00"
}
```

**Error email duplicado (400 Bad Request):**
```json
{
  "mensaje": "Ya existe una persona con el email: juan@email.com"
}
```

### 4. Actualizar persona
```http
PUT /api/personas/{id}
Content-Type: application/json

{
  "telefono": "+999999",
  "direccion": "Nueva Calle 456"
}
```

**Nota:** Solo se actualizan los campos enviados en el body.

**Respuesta exitosa (200 OK):**
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Perez",
  "email": "juan@email.com",
  "telefono": "+999999",
  "direccion": "Nueva Calle 456",
  "createdAt": "2024-10-15T10:30:00",
  "updatedAt": "2024-10-15T11:45:00"
}
```

### 5. Eliminar persona
```http
DELETE /api/personas/{id}
```

**Respuesta exitosa (204 No Content):**
Sin contenido en el body.

**Error (404 Not Found):**
```json
{
  "mensaje": "Persona no encontrada con id: 999"
}
```

## Validaciones

La entidad Persona incluye las siguientes validaciones:

- **nombre**: Obligatorio, máximo 100 caracteres
- **apellido**: Obligatorio, máximo 100 caracteres
- **email**: Obligatorio, formato email válido, único, máximo 100 caracteres
- **telefono**: Opcional, máximo 20 caracteres
- **direccion**: Opcional, tipo TEXT

## Pruebas con cURL

### Crear una persona
```bash
curl -X POST http://localhost:8080/api/personas \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Maria",
    "apellido": "Garcia",
    "email": "maria@email.com",
    "telefono": "+987654321",
    "direccion": "Avenida Principal 789"
  }'
```

### Listar todas las personas
```bash
curl http://localhost:8080/api/personas
```

### Obtener una persona específica
```bash
curl http://localhost:8080/api/personas/1
```

### Actualizar una persona
```bash
curl -X PUT http://localhost:8080/api/personas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "telefono": "+111111111"
  }'
```

### Eliminar una persona
```bash
curl -X DELETE http://localhost:8080/api/personas/1
```

## Tecnologías Utilizadas

- **Spring Boot 3.5.6**
- **Spring Data JPA** - Persistencia de datos
- **Spring Web** - API REST
- **Spring Validation** - Validaciones
- **MySQL Connector** - Driver para MySQL
- **Lombok** - Reducción de código boilerplate
- **Hibernate** - ORM

## Logs

La aplicación está configurada para mostrar las consultas SQL en la consola para debugging:

```properties
spring.jpa.show-sql=true
logging.level.org.hibernate.SQL=DEBUG
```

## Notas Importantes

- La tabla `personas` debe existir previamente en la base de datos
- `hibernate.ddl-auto=none` está configurado para NO modificar el esquema
- Los campos `created_at` y `updated_at` se manejan automáticamente con `@CreationTimestamp` y `@UpdateTimestamp`
- CORS está habilitado para todos los orígenes (`@CrossOrigin(origins = "*")`)

## Autor

Proyecto de demostración de Spring Boot con arquitectura REST API.
