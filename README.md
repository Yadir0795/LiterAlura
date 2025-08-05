# LiterAlura

**LiterAlura** es una aplicación de consola desarrollada con Java 17 y Spring Boot 3.5.4 que permite explorar y registrar libros usando datos públicos de la API [Gutendex](https://gutendex.com/), centrada en obras de dominio público del Proyecto Gutenberg.

## 📦 Características principales

- Consultar libros por nombre.
- Buscar libros por nombre del autor.
- Listar libros guardados en base de datos.
- Ver autores registrados y sus libros.
- Filtrar libros por idioma (Español, Inglés, Francés).
- Base de datos persistente utilizando PostgreSQL.

## 🛠️ Tecnologías utilizadas

- Java 17  
- Spring Boot 3.5.4  
- PostgreSQL 17  
- JPA / Hibernate  
- Jackson para deserialización JSON  
- API Gutendex  

## ⚙️ Configuración necesaria

Antes de ejecutar la aplicación, asegúrate de tener configuradas las siguientes variables de entorno o valores en el archivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
```

## ▶️ Ejecución desde consola

1. Clona el repositorio:
   ```bash
   git clone https://github.com/Yadir0795/LiterAlura
   cd literalura
   ```

2. Ejecuta el proyecto con Maven:
   ```bash
   ./mvnw spring-boot:run
   ```

3. El menú se verá así:

```
📚 Bienvenido a LiterAlura 📚
Seleccione una opción:
1 - Buscar libro por título
2 - Buscar libro por nombre del autor
3 - Listar libros guardados
4 - Listar autores registrados
5 - Listar libros por idioma (es, en, fr)
0 - Salir
```

## 📂 Estructura del proyecto

- `modelos`: Mapea la respuesta de la API externa.
- `entidades`: Clases JPA que representan la base de datos.
- `dto`: Objetos de transferencia para mostrar al usuario.
- `repositorios`: Interfaces para acceso a datos con Spring Data.
- `servicios`: Lógica de negocio.
- `util`: Utilitarios como lectura por consola e impresión.

## 🧑‍💻 Autor

Desarrollado por **Yadir Garcia Córdoba**, como parte del aprendizaje en el programa **Oracle ONE + Alura Latam**.

## 📄 Licencia

Este proyecto es de uso libre bajo la licencia MIT. Puedes usarlo, modificarlo y distribuirlo con o sin fines comerciales, siempre y cuando mantengas esta nota de atribución.
