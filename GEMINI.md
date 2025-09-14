# Gemini Code Assistant Context

## Project Overview

This project is a Spring Boot application that demonstrates how to integrate with AI functionalities through the MCP (Model-Centric Programming) framework. It utilizes the `spring-ai-starter-mcp-server-webflux` dependency, indicating it's a reactive web application built with Spring WebFlux.

**Key Technologies:**

*   **Java 24**
*   **Spring Boot 3.5.6-SNAPSHOT**
*   **Spring WebFlux** for reactive web APIs
*   **Spring AI 1.0.1** for AI integration
*   **Gradle** for dependency management and builds
*   **JUnit 5** for testing

**Architecture:**

The project follows a standard Spring Boot structure. The main application entry point is `SpringMcpDemoApplication.java`. The application is configured via `application.properties` and the build is defined in `build.gradle`.

## Building and Running

### Building the Project

To build the project, use the Gradle wrapper:

```bash
./gradlew build
```

### Running the Application

To run the application, use the following command:

```bash
./gradlew bootRun
```

### Running Tests

To run the tests, use the following command:

```bash
./gradlew test
```

## Development Conventions

*   **Dependency Management:** Dependencies are managed through Gradle. Add new dependencies to the `dependencies` block in `build.gradle`.
*   **Testing:** Tests are written using JUnit 5 and located in the `src/test/java` directory.
*   **Configuration:** Application configuration is managed in the `src/main/resources/application.properties` file.
