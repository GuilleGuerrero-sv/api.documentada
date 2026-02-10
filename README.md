# API Documentada con Spring Boot

Proyecto académico desarrollado con Spring Boot cuyo objetivo es demostrar la
documentación completa de una API REST utilizando Swagger/OpenAPI y Javadoc.

## Objetivo del Proyecto

Documentar completamente una API creada por el grupo, aplicando buenas prácticas
de desarrollo, arquitectura por capas y documentación técnica clara.

## Tecnologías Utilizadas

- Java 17
- Spring Boot
- Spring Web
- SpringDoc OpenAPI (Swagger)
- Maven

## Estructura del Proyecto

El proyecto sigue una arquitectura en capas para separar responsabilidades y
facilitar el mantenimiento del código.

```text
src/main/java/com/grupo/api
├── controller
│   └── TestController.java
├── service
│   └── TestService.java
├── dto
│   └── TestResponse.java
└── ApiDocumentadaApplication.java



- **controller**: Contiene los controladores REST que exponen los endpoints de la API.
- **service**: Contiene la lógica de negocio y servicios de la aplicación.
- **dto**: Define los objetos de transferencia de datos utilizados en las respuestas.
