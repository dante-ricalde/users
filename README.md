### Users API (Spring Boot)

Aplicación RESTful para la creación y gestión de usuarios. Cumple con los requisitos solicitados: Spring Boot, JPA/Hibernate, H2 en memoria, JWT, validaciones, Swagger, pruebas unitarias, y manejo de errores en JSON con el formato `{ "mensaje": "..." }`.

#### Requisitos
- Java 17+ (puede compilarse también con 11 si ajusta la versión en `pom.xml`)
- Maven 3.9+

#### Construcción y ejecución
```
mvn clean package
mvn spring-boot:run
```

La aplicación quedará disponible en `http://localhost:8080`.

Consola H2 (opcional): `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:usersdb`

Swagger UI: `http://localhost:8080/swagger-ui.html`
OpenAPI JSON: `http://localhost:8080/api-docs`

#### Endpoints principales
- POST `/api/usuarios`
  - Crea un usuario. Request (JSON):
  ```json
  {
    "name": "Juan Rodriguez",
    "email": "juan@rodriguez.org",
    "password": "hunter2",
    "phones": [ { "number": "1234567", "citycode": "1", "contrycode": "57" } ]
  }
  ```
  - Respuesta 201 (JSON) con: `id`, `created`, `modified`, `lastLogin`, `token`, `isactive` y los datos del usuario.

- GET `/api/usuarios/{id}`
- GET `/api/usuarios`
- PUT `/api/usuarios/{id}`
- PATCH `/api/usuarios/{id}`
- DELETE `/api/usuarios/{id}`

Todos los endpoints consumen y producen `application/json` únicamente.

#### Validaciones
- El correo se valida contra una expresión regular configurable en `application.yml` (`app.validation.email-regex`).
- La contraseña se valida contra una expresión regular configurable en `application.yml` (`app.validation.password-regex`).

#### Manejo de errores
Todos los errores retornan el cuerpo:
```json
{ "mensaje": "detalle del error" }
```
con el código HTTP apropiado (400, 404, 409, 422, 500, etc.).

#### Base de datos y script
Se usa H2 en memoria. El script de creación de tablas está en `src/main/resources/schema.sql`.

#### JWT
Al crear el usuario se genera un JWT (HS256) con un secreto configurable (`app.security.jwt-secret`) y se persiste en la tabla `users`.

#### Pruebas
Ejecutar:
```
mvn test
```

Incluye pruebas con Spring Boot/MockMvc para los flujos principales.

#### Diagrama simple de la solución
```
+-------------+       +-----------------+       +------------------+       +-----------+
|  Controller | ----> |    Service      | ----> |  Repository/JPA  | ----> |   H2 DB   |
+-------------+       +-----------------+       +------------------+       +-----------+
        |                      |                           |
        | Swagger/OpenAPI      | Validación regex          | Entidades User/Phone
        | Manejo de errores    | Hash contraseña (BCrypt)  | schema.sql
        -> JSON {"mensaje":..}  | JWT persistido            |
```

#### Configuración
Ver `src/main/resources/application.yml` para puertos, JWT, y regex de validación.
