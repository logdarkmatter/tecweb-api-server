```markdown
# Tecweb-API-Server

Tecweb-API-Server is a Spring Boot-based backend application designed to provide RESTful APIs, database management, and security features for the Tecweb platform.

## Features

- **Spring Boot**: Backend framework for building RESTful APIs.
- **Spring Security**: Provides authentication and authorization.
- **Spring Data JPA**: Simplifies database access with Hibernate.
- **Flyway**: Database versioning and migration.
- **PostgreSQL**: Relational database support.
- **Swagger/OpenAPI**: API documentation and testing.
- **Docker**: Containerized deployment with support for multiple profiles.

## Requirements

- **Java 17** or higher
- **Maven** for dependency management
- **PostgreSQL** for the database
- **Docker** and **Docker Compose** (optional for containerized deployment)

## Getting Started

### Build and Run Locally

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd tecweb-api-server
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   java -Dspring.profiles.active=development -jar target/tecweb-api-server.jar
   ```

### Profiles

The application supports the following profiles:

- **development**: For local development.
- **test**: For testing environments.
- **production**: For production deployment.

You can activate a profile by setting the `spring.profiles.active` property.

### Docker Deployment

1. Build the Docker image:
   ```bash
   docker-compose build
   ```

2. Run the application with a specific profile:
   ```bash
   docker-compose up <profile-name>
   ```

   Replace `<profile-name>` with `development`, `test`, or `production`.

### API Documentation

The application provides API documentation using Swagger/OpenAPI. Once the application is running, access the documentation at:

- **Swagger UI**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- **OpenAPI JSON**: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Configuration

### Application Properties

The application uses a parent-child YAML configuration structure:

- `application.yaml`: Common configuration shared across all profiles.
- `application-development.yaml`: Development-specific configuration.
- `application-test.yaml`: Test-specific configuration.
- `application-prod.yaml`: Production-specific configuration.

### Environment Variables

You can override configuration properties using environment variables. For example:

```bash
SPRING_PROFILES_ACTIVE=development
```

```bash
SPRING_PROFILES_ACTIVE=production
```

## Database

The application uses PostgreSQL as the database. Ensure the database is running and accessible before starting the application. Flyway is used for database migrations.

## Logging

The application uses a custom logging pattern for better readability. Logs are written to the console and can be configured further in the `application.yaml` file.

## Reference Documentation

For further reference, please consider the following sections:

- [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.4.2/maven-plugin)
- [Create an OCI image](https://docs.spring.io/spring-boot/3.4.2/maven-plugin/build-image.html)
- [Spring Security](https://docs.spring.io/spring-boot/3.4.2/reference/web/spring-security.html)
- [Spring Data JPA](https://docs.spring.io/spring-boot/3.4.2/reference/data/sql.html#data.sql.jpa-and-spring-data)
- [WebSocket](https://docs.spring.io/spring-boot/3.4.2/reference/messaging/websockets.html)
- [Spring Web](https://docs.spring.io/spring-boot/3.4.2/reference/web/servlet.html)
- [Spring Data Redis (Access+Driver)](https://docs.spring.io/spring-boot/3.4.2/reference/data/nosql.html#data.nosql.redis)

### Guides

The following guides illustrate how to use some features concretely:

- [Securing a Web Application](https://spring.io/guides/gs/securing-web/)
- [Spring Boot and OAuth2](https://spring.io/guides/tutorials/spring-boot-oauth2/)
- [Authenticating a User with LDAP](https://spring.io/guides/gs/authenticating-ldap/)
- [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
- [Using WebSocket to build an interactive web application](https://spring.io/guides/gs/messaging-stomp-websocket/)
- [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
- [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
- [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
- [Messaging with Redis](https://spring.io/guides/gs/messaging-redis/)

## Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository.
2. Create a new branch for your feature or bug fix.
3. Commit your changes and push the branch.
4. Submit a pull request.

## License

This project is licensed under the MIT License. See the `LICENSE` file for details.
```