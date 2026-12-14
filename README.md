# Technical Documentation Management

A Java REST backend for managing products and associated technical documentation.

## Domain model

Produto (product), DocumentoTecnico (technical document), Certificado (certificate).

## Technology stack

- Java 21
- Spring Boot 4.2.0 (as declared in pom.xml)
- Spring Data JPA, Spring MVC and Bean Validation
- SpringDoc OpenAPI 3.2.1
- MySQL 8.4, Docker Compose
- Maven and Lombok

## Architecture

The source includes ProdutoController, DTOs, mappers, services, repositories, entities, exception handling and API documentation packages.

```mermaid
flowchart LR
    S[Service] --> R[Repository]
    R --> E[JPA entities]
    R --> D[(MySQL)]
    M[DTO / Mapper] --> S
```

## Getting started

Requirements: JDK 21 and Docker Compose.

```bash
git clone https://github.com/arthurSchgg/documentation-management.git
cd documentation-management
cp .env.example .env
```

Review the environment variables and replace example passwords with local values. Configure the application environment to match the database settings.

```bash
docker compose up -d
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run`.

## Tests

Run `./mvnw test` with the required database configuration. Test execution and coverage have not been verified.

## Security

Keep local environment files and credentials out of version control. Rotate any credentials previously committed.

## Status

Development project; build and runtime behavior have not been independently verified.

## Author

[Arthur Miguel Schlichting](https://github.com/arthurSchgg)
