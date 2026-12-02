# Employees Service API

Servicio REST en **Java 17** y **Spring Boot** para administrar empleados mediante operaciones CRUD completas, actualización parcial (`PATCH`), autenticación básica, documentación OpenAPI/Swagger, health checks con Actuator y trazabilidad de headers HTTP en logs.

---

## Arquitectura y stack tecnológico

- **Java 17** + **Spring Boot**
- **Spring Web** y **Spring Data JPA**
- **Spring Security** (Basic Auth)
- **H2 Database** (configurable hacia otro motor relacional como MySQL)
- **SpringDoc OpenAPI** (Swagger UI)
- **Spring Boot Actuator** (`/actuator/health`)
- **JUnit 5** y **Mockito** (pruebas unitarias)
- **Maven Wrapper** (`.\mvnw.cmd` en Windows / `./mvnw` en Linux/macOS)
- **Docker**

Estructura general de paquetes bajo `src/main/java/com/example/evaluacion`:
- `controller`: endpoints REST de empleados (`/api/v1/employees`).
- `service` / `service.impl`: interfaz `EmployeeService` y lógica de negocio en `EmployeeServiceImpl`.
- `repository`: repositorios JPA (`EmployeeRepository`).
- `entity`: entidad `Employee`.
- `dto`: objetos de petición (`Create`, `Update`, `Patch`), respuesta (`EmployeeResponse`) y error (`ApiErrorResponse`).
- `mapper`: conversión entre entidades y DTOs.
- `exception`: excepciones de dominio y `GlobalExceptionHandler`.
- `filter`: `RequestLoggingFilter` para registro de peticiones y cabeceras entrantes.
- `config`: configuración de seguridad, OpenAPI y componentes transversales.

---

## Endpoints principales

| Método | Ruta | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/v1/employees` | Crea uno o varios empleados (lote). |
| `GET` | `/api/v1/employees` | Lista todos los empleados. |
| `GET` | `/api/v1/employees/{id}` | Obtiene un empleado por `ID`. |
| `GET` | `/api/v1/employees/search?name=...` | Busca empleados por coincidencia parcial de nombre. |
| `PUT` | `/api/v1/employees/{id}` | Actualiza los datos del empleado. |
| `PATCH` | `/api/v1/employees/{id}` | Actualiza parcialmente solo los campos enviados (no nulos). |
| `DELETE` | `/api/v1/employees/{id}` | Elimina un empleado por `ID`. |
| `GET` | `/actuator/health` | Consulta el estado de salud del servicio (`UP` / `DOWN`). |

---

## Configuración de base de datos (`application.properties`)

El cambio de base de datos se gestiona desde `src/main/resources/application.properties` (o sobrescribiendo estas propiedades con variables de entorno en el servidor).

### 1. H2 (por defecto en desarrollo/pruebas locales)

```properties
spring.datasource.url=jdbc:h2:mem:employeesdb;DB_CLOSE_DELAY=-1
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

-----

## Empaquetar y correr el .jar

.\mvnw.cmd clean package -DskipTests
java -jar .\target\evaluacion-0.0.1-SNAPSHOT.jar