package jrg.ai.spring_mcp_demo.model;

import java.time.LocalDateTime;
import java.util.Map;

public record Person(
    String name,
    String email,
    LocalDateTime addedAt,
    Map<String, String> metadata
) {
    public Person(String name, String email) {
        this(name, email, LocalDateTime.now(), Map.of());
    }

    public Person(String name) {
        this(name, null, LocalDateTime.now(), Map.of());
    }

    public Person(String name, String email, Map<String, String> metadata) {
        this(name, email, LocalDateTime.now(), metadata);
    }
}