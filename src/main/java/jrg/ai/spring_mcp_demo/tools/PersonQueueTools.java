package jrg.ai.spring_mcp_demo.tools;

import jrg.ai.spring_mcp_demo.model.Person;
import jrg.ai.spring_mcp_demo.service.PersonQueueService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class PersonQueueTools {

    private final PersonQueueService queueService;

    public PersonQueueTools(PersonQueueService queueService) {
        this.queueService = queueService;
    }

    @Tool(description = "Add a person to the queue with optional email and metadata")
    public String addPerson(String name, String email, Map<String, String> metadata) {
        if (name == null || name.trim().isEmpty()) {
            return "Error: Person name cannot be empty";
        }

        Person person;
        if (metadata != null && !metadata.isEmpty()) {
            person = new Person(name.trim(), email, metadata);
        } else {
            person = new Person(name.trim(), email);
        }

        queueService.addPerson(person);
        return "Successfully added " + person.name() + " to the queue. Queue size: " + queueService.getQueueSize();
    }

    @Tool(description = "Remove and return the next person from the front of the queue (FIFO - First In, First Out)")
    public String removePersonFIFO() {
        Optional<Person> person = queueService.removePersonFIFO();
        if (person.isPresent()) {
            return "Removed " + person.get().name() + " from the queue (FIFO). Remaining queue size: " + queueService.getQueueSize();
        } else {
            return "Queue is empty - no person to remove";
        }
    }

    @Tool(description = "Remove and return the last person from the back of the queue (LIFO - Last In, First Out)")
    public String removePersonLIFO() {
        Optional<Person> person = queueService.removePersonLIFO();
        if (person.isPresent()) {
            return "Removed " + person.get().name() + " from the queue (LIFO). Remaining queue size: " + queueService.getQueueSize();
        } else {
            return "Queue is empty - no person to remove";
        }
    }

    @Tool(description = "View the next person in line without removing them from the queue")
    public String peekNext() {
        Optional<Person> person = queueService.peekNext();
        if (person.isPresent()) {
            return "Next person in line: " + person.get().name() +
                   (person.get().email() != null ? " (" + person.get().email() + ")" : "") +
                   ". Added at: " + person.get().addedAt();
        } else {
            return "Queue is empty - no next person";
        }
    }

    @Tool(description = "View the last person in the queue without removing them")
    public String peekLast() {
        Optional<Person> person = queueService.peekLast();
        if (person.isPresent()) {
            return "Last person in queue: " + person.get().name() +
                   (person.get().email() != null ? " (" + person.get().email() + ")" : "") +
                   ". Added at: " + person.get().addedAt();
        } else {
            return "Queue is empty - no last person";
        }
    }

    @Tool(description = "Get the current size of the queue")
    public String getQueueSize() {
        int size = queueService.getQueueSize();
        return "Current queue size: " + size + (size == 1 ? " person" : " people");
    }

    @Tool(description = "List all people currently in the queue in order")
    public String listQueue() {
        List<Person> people = queueService.listQueue();
        if (people.isEmpty()) {
            return "Queue is empty";
        }

        StringBuilder result = new StringBuilder("Current queue (" + people.size() + " people):\n");
        for (int i = 0; i < people.size(); i++) {
            Person person = people.get(i);
            result.append((i + 1)).append(". ").append(person.name());
            if (person.email() != null) {
                result.append(" (").append(person.email()).append(")");
            }
            result.append(" - added: ").append(person.addedAt()).append("\n");
        }
        return result.toString();
    }

    @Tool(description = "Clear all people from the queue")
    public String clearQueue() {
        int oldSize = queueService.getQueueSize();
        queueService.clearQueue();
        return "Cleared queue. Removed " + oldSize + " people.";
    }

    @Tool(description = "Search for a person in the queue by name")
    public String findPerson(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Error: Search name cannot be empty";
        }

        Optional<Person> person = queueService.findPerson(name.trim());
        if (person.isPresent()) {
            return "Found: " + person.get().name() +
                   (person.get().email() != null ? " (" + person.get().email() + ")" : "") +
                   " - added at: " + person.get().addedAt();
        } else {
            return "Person named '" + name + "' not found in queue";
        }
    }

    @Tool(description = "Get queue statistics including size, oldest/newest entries, and next/last persons")
    public String getQueueStats() {
        Map<String, Object> stats = queueService.getQueueStats();

        StringBuilder result = new StringBuilder("Queue Statistics:\n");
        result.append("Size: ").append(stats.get("size")).append("\n");
        result.append("Empty: ").append(stats.get("isEmpty")).append("\n");

        if (!(Boolean) stats.get("isEmpty")) {
            result.append("Oldest entry: ").append(stats.get("oldestEntry")).append("\n");
            result.append("Newest entry: ").append(stats.get("newestEntry")).append("\n");
            result.append("Next person (FIFO): ").append(stats.get("nextPerson")).append("\n");
            result.append("Last person (LIFO): ").append(stats.get("lastPerson")).append("\n");
        }

        return result.toString();
    }
}