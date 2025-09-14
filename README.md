# spring-ai-mcp-example
This is an example of how to make a spring boot application work with AI through MCP

## Running the MCP Server

To run the MCP server, you need to configure the `.mcp.json` file and then start the Spring Boot application.

### 1. Configure `.mcp.json`

Add the following configuration to your `.mcp.json` file. This configures a Server-Sent Events (SSE) endpoint for the `peopleQueue`.

```json
{
  "peopleQueue": {
    "type": "sse",
    "url": "http://localhost:8081/sse"
  }
}
```

### 2. Start the Server

Once `.mcp.json` is configured, you can start the Spring Boot application using Gradle:

```bash
./gradlew bootRun
```

The server will start on `http://localhost:8081` by default. The SSE endpoint for the `peopleQueue` will be available at `http://localhost:8081/sse`.
