API TechLab

Proyecto final desarrollado con Spring Boot, JPA y MySQL para la gestión de productos y categorías de una tienda mediante una API REST.

Tecnologías utilizadas

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* REST API

Funcionalidades

* CRUD completo de productos
* Búsqueda por ID
* Búsqueda por nombre
* Filtrado por categoría
* Cálculo del valor total del inventario
* Relación entre Productos y Categorías
* DTO para mostrar productos con categoría
* Validaciones con Bean Validation
* Manejo centralizado de excepciones con @RestControllerAdvice
* Persistencia de datos con Spring Data JPA y MySQL

Dependencias principales

* Spring Boot Web
* Spring Data JPA
* MySQL Connector J
* Spring Boot Validation

Estructura del proyecto

- controller
- service
- repository
- model
- dto
- exception
- util

Configuración de base de datos

Crear una base de datos MySQL llamada:

CREATE DATABASE tienda;

Configurar los datos de conexión en:

src/main/resources/application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/tienda
spring.datasource.username=root
spring.datasource.password=

Cómo ejecutar el proyecto

1. Clonar el repositorio
git clone https://github.com/facundoayala1977/api-techlab.git
2. Abrir el proyecto en VS Code o IntelliJ

3. Crear la base de datos tienda

4. Verificar la configuración de MySQL

5. Ejecutar la aplicación

mvn spring-boot:run

La API quedará disponible en:

http://localhost:8080

Endpoints

Productos

    Método  	Endpoint
     GET	  /productos
     GET	  /productos/{id}
     POST	  /productos
     PUT	  /productos/{id}
     DELETE	  /productos/{id}

Consultas

    Método  	Endpoint
     GET	  /productos?nombre={nombre}
     GET	  /productos/categoria/{categoria}
     GET	  /productos/con-categoria
     GET	  /productos/valor-inventario

Pruebas

El proyecto incluye un archivo:

pruebas.http

con ejemplos para probar todos los endpoints y validar los casos de error.

Autor
Facundo Ayala
Proyecto Final - Java Back-End