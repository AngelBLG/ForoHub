# ForoHub - Challenge ForoHub
Este proyecto es una API REST desarrollada para el Challenge de Oracle Next Education + Alura Latam. Es un sistema de foro donde los usuarios pueden registrar, listar, actualizar y eliminar tópicos (preguntas).

## Características
- **Seguridad:** Implementación de autenticación y autorización mediante **JWT (JSON Web Tokens)**.
- **CRUD Completo:** Gestión total de tópicos en la base de datos.
- **Validaciones:** Uso de Bean Validation para asegurar la integridad de los datos.
- **Paginación:** Las consultas de listado están optimizadas con Spring Data Pageable.

## Tecnologías Utilizadas
* **Java 17**
* **Spring Boot 3**
* **MySQL** 
* **Spring Security**
* **Lombok**
* **Flyway** 
* **Maven**
* **IntelliJ IDEA**
* **Insomnia**

---

## Demostración de Funcionamiento

### 1. Autenticación (Login)
Para acceder a los endpoints, el usuario debe autenticarse para recibir un Token JWT.
![Login](img/01-login.png)

### 2. Registro de Tópicos (POST)
Endpoint para crear nuevas preguntas en el foro. Requiere el Token en el header.
![POST Topicos](img/02-registro-topico.png)

### 3. Listado de Tópicos (GET)
Muestra todos los tópicos con paginación y ordenamiento por fecha.
![GET Listado](img/03-listado-topicos.png)

### 4. Actualización y Eliminación
Ejemplo de cómo se modifican y eliminan los registros de forma segura.
![PUT Update](img/05-actualizar-topico.png)
![DELETE](img/06-eliminar-topico.png)

### 5. Base de Datos
Se muestra las tablas con los registros creados, detallados, actualizados o eliminados.
![DATABASE](img/07-base-de-datos.png)

---

## Configuración del Proyecto
1. Clona el repositorio.
2. Configura tus credenciales de MySQL en `src/main/resources/application.properties`.
3. Ejecuta la aplicación con tu IDE favorito (IntelliJ recomendado).
4. Usa Insomnia o Postman para probar los endpoints.

## 👤 Angel Nicolas Contreras Condori
GitHub [https://github.com/AngelBLG]
