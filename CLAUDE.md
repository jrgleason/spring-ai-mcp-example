# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## IMPORTANT: Never run commands that will start or build the application (gradle build, gradle bootRun). Instead prompt the user to do this for you!

## Project Overview

This is a Spring Boot demo application that demonstrates integration with AI functionalities through the MCP (Model-Centric Programming) framework. It uses Spring WebFlux for reactive programming and Spring AI for AI integration.

## Tech Stack

- **Java 24** with modern toolchain
- **Spring Boot 3.5.6-SNAPSHOT**
- **Spring WebFlux** for reactive web programming
- **Spring AI 1.0.1** with MCP server support
- **Gradle 8.14.3** for build management
- **JUnit 5** (Jupiter) for testing - **REQUIRED** (no JUnit 4 compatibility)
- **Cucumber 7.18.0** for BDD testing with JUnit 5 Platform Engine

## Essential Commands

### Build and Run
```bash
./gradlew build          # Build the entire project
./gradlew bootRun        # Run the Spring Boot application
./gradlew test           # Run all tests
./gradlew clean          # Clean build directory
```

### Development Tasks
```bash
./gradlew check          # Run all verification tasks
./gradlew javadoc        # Generate API documentation
./gradlew tasks          # List all available tasks
```

## Architecture

- **Main class**: `jrg.ai.spring_mcp_demo.SpringMcpDemoApplication`
- **Package structure**: `jrg.ai.spring_mcp_demo`
- **Configuration**: Standard Spring Boot with `application.properties`
- **Testing**: Uses `@SpringBootTest` for integration tests

## Key Dependencies

- `spring-boot-starter-webflux` - Reactive web framework
- `spring-ai-starter-mcp-server-webflux` - Spring AI MCP integration
- Spring AI BOM for version management

## Development Conventions

- Follows standard Spring Boot project structure
- Uses reactive programming patterns with WebFlux
- Java 24 language features are available
- Standard Maven/Gradle directory layout (`src/main/java`, `src/test/java`)

## Task Completion Checklist

After making changes, always run:
1. `./gradlew build` - Ensure compilation succeeds
2. `./gradlew test` - Verify all tests pass
3. `./gradlew bootRun` - Quick verification that application starts