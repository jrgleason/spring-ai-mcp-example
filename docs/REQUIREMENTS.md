# Spring AI MCP Server Example - Requirements

## Project Overview
Create a comprehensive example demonstrating how to build a Spring Boot application that serves as an MCP (Model Context Protocol) server, integrating with Claude Code for AI-powered development workflows.

## Core Requirements

### 1. MCP Server Implementation
- **Spring AI MCP Integration**: Utilize `spring-ai-starter-mcp-server-webflux` for reactive MCP server capabilities
- **WebFlux Transport (REQUIRED)**: Use Spring WebFlux (Reactive SSE) transport as specified in Spring AI documentation
  - Reactive transport using `WebFluxSseServerTransportProvider`
  - Automatically configured reactive SSE endpoints at `/sse` and `/mcp/message`
  - Server-Sent Events (SSE) for real-time communication with Claude Code
  - Includes `spring-boot-starter-webflux` and `mcp-spring-webflux` dependencies
  - **Note**: WebFlux is preferred over WebMVC for reactive applications as per Spring AI docs
- **Tool Implementation**: Create @Tool annotated methods using `org.springframework.ai.tool.annotation.Tool`
- **Server Type**: Configure as ASYNC type (`spring.ai.mcp.server.type=ASYNC`) for optimal reactive performance with WebFlux
- **Configuration**: Proper Spring Boot configuration for MCP server settings with WebFlux-specific properties

### 2. Sample Service Ideas
Based on research and practical needs, potential sample services include:

#### A. Task Management Service
- Create, update, delete, and list tasks
- Mark tasks as complete/incomplete
- Search and filter tasks
- Priority management
- **MCP Tools**: `createTask`, `updateTask`, `deleteTask`, `listTasks`, `searchTasks`

#### B. Code Generation Assistant Service
- Generate boilerplate code (controllers, services, entities)
- Create test templates
- Generate documentation
- Code formatting utilities
- **MCP Tools**: `generateController`, `generateService`, `generateTests`, `formatCode`

#### C. Project Analysis Service
- Analyze project structure
- Identify dependencies
- Find unused code
- Generate project reports
- **MCP Tools**: `analyzeProject`, `findUnusedCode`, `generateReport`

#### D. Person Queue Management Service (Selected)
- In-memory queue for managing people/participants
- Support both FIFO (First In, First Out) and LIFO (Last In, First Out) operations
- Queue inspection and management capabilities
- Person data with metadata support
- **MCP Tools**: `addPerson`, `removePersonFIFO`, `removePersonLIFO`, `peekNext`, `peekLast`, `getQueueSize`, `listQueue`, `clearQueue`, `findPerson`, `getQueueStats`

### 3. Testing Strategy
- **BDD Testing**: Integrate Cucumber for behavior-driven development with **JUnit 5** (Jupiter)
- **Gherkin Features**: Write executable specifications for MCP tool behaviors
- **JUnit 5 Platform**: Use JUnit Platform Engine for Cucumber integration (`cucumber-junit-platform-engine`)
- **Spring Boot Test Integration**: Use `@SpringBootTest` with Cucumber context and `@CucumberContextConfiguration`
- **Gradle Integration**: Configure Cucumber test execution in Gradle build with JUnit 5 compatibility
- **Configuration**: Use `junit-platform.properties` for Cucumber engine configuration

### 4. Technical Stack (2025)
- **Java 24** with modern language features
- **Spring Boot 3.5.6-SNAPSHOT**
- **Spring AI 1.0.1** with MCP server support
- **Spring WebFlux** for reactive programming
- **Gradle 8.14.3** for build management
- **Cucumber 7.18.0** for BDD testing with JUnit 5 Platform Engine
- **JUnit 5** (Jupiter) for unit testing - **REQUIRED** (no JUnit 4 compatibility)

### 5. Project Structure
```
src/
├── main/java/jrg/ai/spring_mcp_demo/
│   ├── SpringMcpDemoApplication.java
│   ├── config/
│   │   └── McpServerConfig.java
│   ├── service/
│   │   └── [SampleService].java
│   └── tools/
│       └── [SampleService]Tools.java
├── test/java/
│   ├── integration/
│   │   └── CucumberIntegrationTest.java
│   ├── steps/
│   │   └── [SampleService]StepDefinitions.java
│   └── unit/
└── test/resources/
    └── features/
        └── [sample-service].feature
```

### 6. Documentation Requirements
- Comprehensive README with setup instructions
- API documentation for MCP tools
- BDD test scenarios in Gherkin format
- Integration examples with Claude Code
- Troubleshooting guide

## Success Criteria
1. MCP server successfully starts and registers tools
2. Claude Code can discover and call MCP tools
3. All BDD tests pass with Gradle build
4. Sample service demonstrates real-world utility
5. Clear documentation for replication

## Next Steps
1. Choose final sample service implementation
2. Create project structure and configuration
3. Implement sample service with MCP tools
4. Write comprehensive BDD tests
5. Create documentation and examples