package jrg.ai.spring_mcp_demo.tools;

import jrg.ai.spring_mcp_demo.service.PersonQueueService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import jrg.ai.spring_mcp_demo.model.Person;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PersonQueueToolsTest {

    @Mock
    private PersonQueueService queueService;

    @InjectMocks
    private PersonQueueTools personQueueTools;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addPerson_emptyName_returnsError() {
        String result = personQueueTools.addPerson("", "test@example.com", null);
        assertEquals("Error: Person name cannot be empty", result);
        verifyNoInteractions(queueService);
    }

    @Test
    void addPerson_nullName_returnsError() {
        String result = personQueueTools.addPerson(null, "test@example.com", null);
        assertEquals("Error: Person name cannot be empty", result);
        verifyNoInteractions(queueService);
    }

    @Test
    void removePersonFIFO_emptyQueue_returnsEmptyMessage() {
        when(queueService.removePersonFIFO()).thenReturn(Optional.empty());
        String result = personQueueTools.removePersonFIFO();
        assertEquals("Queue is empty - no person to remove", result);
        verify(queueService, times(1)).removePersonFIFO();
    }

    @Test
    void removePersonLIFO_emptyQueue_returnsEmptyMessage() {
        when(queueService.removePersonLIFO()).thenReturn(Optional.empty());
        String result = personQueueTools.removePersonLIFO();
        assertEquals("Queue is empty - no person to remove", result);
        verify(queueService, times(1)).removePersonLIFO();
    }

    @Test
    void peekNext_emptyQueue_returnsEmptyMessage() {
        when(queueService.peekNext()).thenReturn(Optional.empty());
        String result = personQueueTools.peekNext();
        assertEquals("Queue is empty - no next person", result);
        verify(queueService, times(1)).peekNext();
    }

    @Test
    void peekLast_emptyQueue_returnsEmptyMessage() {
        when(queueService.peekLast()).thenReturn(Optional.empty());
        String result = personQueueTools.peekLast();
        assertEquals("Queue is empty - no last person", result);
        verify(queueService, times(1)).peekLast();
    }

    @Test
    void findPerson_emptyName_returnsError() {
        String result = personQueueTools.findPerson("");
        assertEquals("Error: Search name cannot be empty", result);
        verifyNoInteractions(queueService);
    }

    @Test
    void findPerson_nullName_returnsError() {
        String result = personQueueTools.findPerson(null);
        assertEquals("Error: Search name cannot be empty", result);
        verifyNoInteractions(queueService);
    }

    @Test
    void getQueueSize_singlePerson_returnsSingularMessage() {
        when(queueService.getQueueSize()).thenReturn(1);
        String result = personQueueTools.getQueueSize();
        assertEquals("Current queue size: 1 person", result);
        verify(queueService, times(1)).getQueueSize();
    }

    @Test
    void listQueue_emptyQueue_returnsEmptyMessage() {
        when(queueService.listQueue()).thenReturn(Collections.emptyList());
        String result = personQueueTools.listQueue();
        assertEquals("Queue is empty", result);
        verify(queueService, times(1)).listQueue();
    }

    @Test
    void getQueueStats_emptyQueue_returnsCorrectStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("size", 0);
        stats.put("isEmpty", true);
        when(queueService.getQueueStats()).thenReturn(stats);

        String result = personQueueTools.getQueueStats();
        String expected = "Queue Statistics:\nSize: 0\nEmpty: true\n";
        assertEquals(expected, result);
        verify(queueService, times(1)).getQueueStats();
    }

    @Test
    void addPerson_withMetadata_addsPersonAndReturnsSuccess() {
        Person person = new Person("Charlie", "charlie@example.com", Map.of("city", "London"));
        when(queueService.getQueueSize()).thenReturn(1);
        String result = personQueueTools.addPerson("Charlie", "charlie@example.com", Map.of("city", "London"));
        assertEquals("Successfully added Charlie to the queue. Queue size: 1", result);
        verify(queueService, times(1)).addPerson(any(Person.class));
    }

    @Test
    void addPerson_withoutMetadata_addsPersonAndReturnsSuccess() {
        Person person = new Person("David", "david@example.com");
        when(queueService.getQueueSize()).thenReturn(1);
        String result = personQueueTools.addPerson("David", "david@example.com", null);
        assertEquals("Successfully added David to the queue. Queue size: 1", result);
        verify(queueService, times(1)).addPerson(any(Person.class));
    }

    @Test
    void listQueue_withPeople_returnsFormattedList() {
        Person alice = new Person("Alice", "alice@example.com");
        Person bob = new Person("Bob", null);
        when(queueService.listQueue()).thenReturn(List.of(alice, bob));

        String result = personQueueTools.listQueue();
        String expected = "Current queue (" + 2 + " people):\n1. Alice (alice@example.com) - added: " + alice.addedAt() + "\n2. Bob - added: " + bob.addedAt() + "\n";
        assertEquals(expected, result);
        verify(queueService, times(1)).listQueue();
    }

    @Test
    void findPerson_personFound_returnsFoundMessage() {
        Person alice = new Person("Alice", "alice@example.com");
        when(queueService.findPerson("Alice")).thenReturn(Optional.of(alice));
        String result = personQueueTools.findPerson("Alice");
        assertEquals("Found: Alice (alice@example.com) - added at: " + alice.addedAt(), result);
        verify(queueService, times(1)).findPerson("Alice");
    }

    @Test
    void findPerson_personNotFound_returnsNotFoundMessage() {
        when(queueService.findPerson("Zoe")).thenReturn(Optional.empty());
        String result = personQueueTools.findPerson("Zoe");
        assertEquals("Person named 'Zoe' not found in queue", result);
        verify(queueService, times(1)).findPerson("Zoe");
    }

    @Test
    void getQueueSize_multiplePeople_returnsPluralMessage() {
        when(queueService.getQueueSize()).thenReturn(5);
        String result = personQueueTools.getQueueSize();
        assertEquals("Current queue size: 5 people", result);
        verify(queueService, times(1)).getQueueSize();
    }
}