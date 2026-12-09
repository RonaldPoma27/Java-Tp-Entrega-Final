# Java-Tp-Entrega-Final

API REST para administrar artículos. Está desarrollada con Java 17, Spring Boot, Spring Data JPA y MySQL. Permite crear, consultar, actualizar y eliminar artículos.

## Requisitos

- JDK 17 o superior.
- Maven 3.6 o superior (o Maven Wrapper, si se agrega al proyecto).
- MySQL en ejecución.

## Configurar MySQL

La aplicación se conecta por defecto a `localhost:3306`, a la base `articulos_db`, con usuario `root` y contraseña vacía. Creá la base antes de iniciar la aplicación:

```sql
CREATE DATABASE articulos_db;
```

Si tus datos de conexión son distintos, editá `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/articulos_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

Hibernate actualiza el esquema de tablas automáticamente (`ddl-auto=update`). La base de datos debe existir previamente.

## Ejecutar

Desde la carpeta del proyecto, ejecutá:

```bash
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Endpoints

Todos los endpoints usan la ruta base `/api/articulos`.

| Método | Ruta | Descripción | Respuesta esperada |
|---|---|---|---|
| `GET` | `/api/articulos` | Lista todos los artículos. | `200 OK` |
| `GET` | `/api/articulos/{id}` | Busca un artículo por ID. | `200 OK` o `404 Not Found` |
| `POST` | `/api/articulos` | Crea un artículo. | Artículo creado |
| `PUT` | `/api/articulos/{id}` | Reemplaza los datos de un artículo existente. | `200 OK` o `404 Not Found` |
| `DELETE` | `/api/articulos/{id}` | Elimina un artículo. | `204 No Content` o `404 Not Found` |

El cuerpo JSON para crear o actualizar tiene este formato:

```json
{
  "nombre": "Teclado",
  "precio": 25000.0
}
```

## Organización del código

- `controller`: recibe las peticiones HTTP y devuelve las respuestas.
- `service`: define y ejecuta las operaciones de la aplicación.
- `repository`: usa Spring Data JPA para consultar y guardar datos en MySQL.
- `model/Articulo`: representa el artículo y se mapea a la tabla `articulo`.
- `ArticuloApiApplication`: punto de entrada que inicia Spring Boot y el servidor web integrado.
