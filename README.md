🚀 Tecnologías

Java 17

Spring Boot 3.4.12

Spring Web (REST)

Spring WebFlux (WebClient)

Maven

JUnit / Spring Boot Test

🧩 Arquitectura

El proyecto sigue una arquitectura clara y mantenible:

Controller → Expone los endpoints REST

Service → Contiene la lógica de negocio

Client (WebClient) → Consume la API externa de Rick and Morty

DTOs → Manejo de datos de entrada y salida

📁 Estructura del Proyecto
rickmorty-backend
├── .mvn/
├── src
│   ├── main
│   │   ├── java/com/edc
│   │   │   ├── controller
│   │   │   ├── service
│   │   │   ├── client
│   │   │   └── dto
│   │   └── resources
│   │       └── application.yml
│   └── test
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md

🔗 API Externa Consumida

Este backend consume datos desde:

Rick and Morty API

https://rickandmortyapi.com/api

