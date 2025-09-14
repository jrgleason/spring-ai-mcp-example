Feature: Person Queue Management
  As a user of the MCP server
  I want to manage a queue of people
  So that I can add, remove, and inspect people in FIFO and LIFO order

  Background:
    Given an empty person queue

  Scenario: Adding people to the queue
    When I add "Alice" to the queue
    Then the queue size should be 1
    When I add "Bob" with email "bob@example.com" to the queue
    Then the queue size should be 2
    And the queue should contain "Alice" and "Bob"

  Scenario: Removing people from queue using FIFO
    Given a queue with "Alice", "Bob", "Charlie"
    When I remove a person using FIFO
    Then the removed person should be "Alice"
    And the queue size should be 2
    When I remove a person using FIFO
    Then the removed person should be "Bob"
    And the queue size should be 1

  Scenario: Removing people from queue using LIFO
    Given a queue with "Alice", "Bob", "Charlie"
    When I remove a person using LIFO
    Then the removed person should be "Charlie"
    And the queue size should be 2
    When I remove a person using LIFO
    Then the removed person should be "Bob"
    And the queue size should be 1

  Scenario: Peeking at next and last persons
    Given a queue with "Alice", "Bob", "Charlie"
    When I peek at the next person
    Then I should see "Alice"
    When I peek at the last person
    Then I should see "Charlie"
    And the queue size should remain 3

  Scenario: Clearing the queue
    Given a queue with "Alice", "Bob", "Charlie"
    When I clear the queue
    Then the queue size should be 0
    And the queue should be empty

  Scenario: Finding a person in the queue
    Given a queue with "Alice", "Bob", "Charlie"
    When I search for "Bob"
    Then I should find "Bob" in the queue
    When I search for "Dave"
    Then I should not find "Dave" in the queue

  Scenario: Getting queue statistics
    Given a queue with "Alice", "Bob", "Charlie"
    When I get queue statistics
    Then the statistics should show 3 people
    And the next person should be "Alice"
    And the last person should be "Charlie"

  Scenario: Handling empty queue operations
    Given an empty person queue
    When I try to remove a person using FIFO
    Then I should get an empty queue message
    When I try to peek at the next person
    Then I should get an empty queue message
    When I get queue statistics
    Then the statistics should show the queue is empty