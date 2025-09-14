package jrg.ai.spring_mcp_demo.service;

import jrg.ai.spring_mcp_demo.model.Person;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedDeque;

@Service
public class PersonQueueService {

    private final ConcurrentLinkedDeque<Person> queue = new ConcurrentLinkedDeque<>();

    public void addPerson(Person person) {
        queue.addLast(person);
    }

    public Optional<Person> removePersonFIFO() {
        return Optional.ofNullable(queue.pollFirst());
    }

    public Optional<Person> removePersonLIFO() {
        return Optional.ofNullable(queue.pollLast());
    }

    public Optional<Person> peekNext() {
        return Optional.ofNullable(queue.peekFirst());
    }

    public Optional<Person> peekLast() {
        return Optional.ofNullable(queue.peekLast());
    }

    public int getQueueSize() {
        return queue.size();
    }

    public List<Person> listQueue() {
        return new ArrayList<>(queue);
    }

    public void clearQueue() {
        queue.clear();
    }

    public Optional<Person> findPerson(String name) {
        return queue.stream()
                .filter(person -> person.name().equalsIgnoreCase(name))
                .findFirst();
    }

    public Map<String, Object> getQueueStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("size", queue.size());
        stats.put("isEmpty", queue.isEmpty());

        if (!queue.isEmpty()) {
            stats.put("oldestEntry", queue.peekFirst().addedAt());
            stats.put("newestEntry", queue.peekLast().addedAt());
            stats.put("nextPerson", queue.peekFirst().name());
            stats.put("lastPerson", queue.peekLast().name());
        }

        return stats;
    }
}