# Spring AI MCP Server Example - TODO List

## Phase 1: Foundation Setup ✅
- [x] Research Spring AI MCP server documentation
- [x] Research Playwright MCP integration patterns
- [x] Research Gherkin/Cucumber integration with Spring Boot and Gradle
- [x] Create docs folder and REQUIREMENTS.md

## Phase 2: Service Design & Implementation
- [ ] **Choose sample service implementation** - Decide between Task Management, File Management, Code Generation, or Project Analysis service
- [ ] **Create project structure and configuration**
  - [ ] Set up MCP server configuration
  - [ ] Create service and tools package structure
  - [ ] Configure application properties for MCP
- [ ] **Implement sample service with MCP tools**
  - [ ] Create core service class with business logic
  - [ ] Implement @Tool annotated methods for MCP
  - [ ] Add proper error handling and validation
  - [ ] Create MethodToolCallbackProvider configuration

## Phase 3: Testing Implementation
- [ ] **Write comprehensive BDD tests**
  - [ ] Add Cucumber dependencies to build.gradle
  - [ ] Create feature files with Gherkin scenarios
  - [ ] Implement Cucumber step definitions
  - [ ] Set up Spring Boot test integration
  - [ ] Configure Gradle to run Cucumber tests

## Phase 4: Documentation & Examples
- [ ] **Create documentation and examples**
  - [ ] Update README with setup instructions
  - [ ] Document MCP tool API
  - [ ] Provide Claude Code integration examples
  - [ ] Create troubleshooting guide
  - [ ] Add deployment instructions

## Phase 5: Validation & Refinement
- [ ] **End-to-end testing**
  - [ ] Test MCP server startup and tool registration
  - [ ] Validate Claude Code can discover and call tools
  - [ ] Verify all Gradle build tasks succeed
  - [ ] Confirm BDD scenarios execute correctly

## Sample Service Decision Points

### Selected: Person Queue Management Service ✅
**Pros:**
- Perfect for demonstrating state management
- Clear FIFO/LIFO queue operations
- Easy to test with BDD scenarios
- Interactive and intuitive for users

**MCP Tools to Implement:**
1. `addPerson(name, email?, metadata?)` - Add person to queue
2. `removePersonFIFO()` - Remove from front (First In, First Out)
3. `removePersonLIFO()` - Remove from back (Last In, First Out)
4. `peekNext()` - View next person in FIFO order without removing
5. `peekLast()` - View last person in LIFO order without removing
6. `getQueueSize()` - Get current queue length
7. `listQueue()` - View all people in queue order
8. `clearQueue()` - Empty the entire queue
9. `findPerson(name)` - Search for person in queue
10. `getQueueStats()` - Queue statistics and metadata

**Person Data Model:**
```java
public record Person(
    String name,
    String email,
    LocalDateTime addedAt,
    Map<String, String> metadata
) {}
```

### Alternative: Task Management Service
**MCP Tools:**
1. `createTask(title, description, priority?)`
2. `updateTask(id, updates)`
3. `deleteTask(id)`
4. `listTasks(status?, priority?)`
5. `markTaskComplete(id)`
6. `searchTasks(query)`

## BDD Test Scenarios for Person Queue Service

### Key Gherkin Scenarios:
```gherkin
Feature: Person Queue FIFO Operations
  Scenario: Adding and removing people in FIFO order
    Given an empty person queue
    When I add "Alice" to the queue
    And I add "Bob" to the queue
    And I add "Charlie" to the queue
    Then the queue size should be 3
    When I remove a person using FIFO
    Then the removed person should be "Alice"
    And the queue size should be 2

Feature: Person Queue LIFO Operations
  Scenario: Adding and removing people in LIFO order
    Given a queue with "Alice", "Bob", "Charlie"
    When I remove a person using LIFO
    Then the removed person should be "Charlie"
    And the queue size should be 2

Feature: Queue Inspection
  Scenario: Peeking at next and last persons
    Given a queue with "Alice", "Bob", "Charlie"
    When I peek at the next person
    Then I should see "Alice"
    When I peek at the last person
    Then I should see "Charlie"
    And the queue size should remain 3
```

## Next Immediate Actions
1. ✅ **Decide on sample service** - Person Queue Management Service selected
2. **Set up Gradle dependencies** - Add Cucumber and Spring AI MCP dependencies
3. **Create basic MCP configuration** - Enable WebFlux transport and tool registration
4. **Implement Person Queue Service** - Start with core queue operations and Person record
5. **Create MCP Tools** - Begin with `addPerson` and `removePersonFIFO` as proof of concept