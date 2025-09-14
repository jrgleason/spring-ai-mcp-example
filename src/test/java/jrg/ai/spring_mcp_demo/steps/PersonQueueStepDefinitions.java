package jrg.ai.spring_mcp_demo.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import jrg.ai.spring_mcp_demo.model.Person;
import jrg.ai.spring_mcp_demo.service.PersonQueueService;
import jrg.ai.spring_mcp_demo.tools.PersonQueueTools;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class PersonQueueStepDefinitions extends SpringCucumberConfig {

    @Autowired
    private PersonQueueService queueService;

    @Autowired
    private PersonQueueTools queueTools;

    private String lastResult;
    private String lastRemovedPerson;

    @Given("an empty person queue")
    public void anEmptyPersonQueue() {
        queueService.clearQueue();
        assertEquals(0, queueService.getQueueSize());
    }

    @Given("a queue with {string}, {string}, {string}")
    public void aQueueWithPeople(String person1, String person2, String person3) {
        queueService.clearQueue();
        queueService.addPerson(new Person(person1));
        queueService.addPerson(new Person(person2));
        queueService.addPerson(new Person(person3));
    }

    @When("I add {string} to the queue")
    public void iAddPersonToTheQueue(String name) {
        lastResult = queueTools.addPerson(name, null, null);
    }

    @When("I add {string} with email {string} to the queue")
    public void iAddPersonWithEmailToTheQueue(String name, String email) {
        lastResult = queueTools.addPerson(name, email, null);
    }

    @When("I remove a person using FIFO")
    public void iRemoveAPersonUsingFIFO() {
        lastResult = queueTools.removePersonFIFO();
        // Extract person name from result for verification
        if (lastResult.startsWith("Removed ")) {
            lastRemovedPerson = lastResult.substring(8, lastResult.indexOf(" from"));
        }
    }

    @When("I remove a person using LIFO")
    public void iRemoveAPersonUsingLIFO() {
        lastResult = queueTools.removePersonLIFO();
        // Extract person name from result for verification
        if (lastResult.startsWith("Removed ")) {
            lastRemovedPerson = lastResult.substring(8, lastResult.indexOf(" from"));
        }
    }

    @When("I peek at the next person")
    public void iPeekAtTheNextPerson() {
        lastResult = queueTools.peekNext();
    }

    @When("I peek at the last person")
    public void iPeekAtTheLastPerson() {
        lastResult = queueTools.peekLast();
    }

    @When("I clear the queue")
    public void iClearTheQueue() {
        lastResult = queueTools.clearQueue();
    }

    @When("I search for {string}")
    public void iSearchForPerson(String name) {
        lastResult = queueTools.findPerson(name);
    }

    @When("I get queue statistics")
    public void iGetQueueStatistics() {
        lastResult = queueTools.getQueueStats();
    }

    @When("I try to remove a person using FIFO")
    public void iTryToRemoveAPersonUsingFIFO() {
        lastResult = queueTools.removePersonFIFO();
    }

    @When("I try to peek at the next person")
    public void iTryToPeekAtTheNextPerson() {
        lastResult = queueTools.peekNext();
    }

    @Then("the queue size should be {int}")
    public void theQueueSizeShouldBe(int expectedSize) {
        assertEquals(expectedSize, queueService.getQueueSize());
    }

    @Then("the removed person should be {string}")
    public void theRemovedPersonShouldBe(String expectedName) {
        assertEquals(expectedName, lastRemovedPerson);
    }

    @Then("I should see {string}")
    public void iShouldSeePerson(String expectedName) {
        assertTrue(lastResult.contains(expectedName));
    }

    @Then("the queue size should remain {int}")
    public void theQueueSizeShouldRemain(int expectedSize) {
        assertEquals(expectedSize, queueService.getQueueSize());
    }

    @Then("the queue should be empty")
    public void theQueueShouldBeEmpty() {
        assertEquals(0, queueService.getQueueSize());
    }

    @Then("I should find {string} in the queue")
    public void iShouldFindPersonInTheQueue(String name) {
        assertTrue(lastResult.contains("Found: " + name));
    }

    @Then("I should not find {string} in the queue")
    public void iShouldNotFindPersonInTheQueue(String name) {
        assertTrue(lastResult.contains("not found"));
    }

    @Then("the statistics should show {int} people")
    public void theStatisticsShouldShowPeople(int count) {
        assertTrue(lastResult.contains("Size: " + count));
    }

    @Then("the next person should be {string}")
    public void theNextPersonShouldBe(String name) {
        assertTrue(lastResult.contains("Next person (FIFO): " + name));
    }

    @Then("the last person should be {string}")
    public void theLastPersonShouldBe(String name) {
        assertTrue(lastResult.contains("Last person (LIFO): " + name));
    }

    @Then("I should get an empty queue message")
    public void iShouldGetAnEmptyQueueMessage() {
        assertTrue(lastResult.toLowerCase().contains("empty"));
    }

    @Then("the statistics should show the queue is empty")
    public void theStatisticsShouldShowTheQueueIsEmpty() {
        assertTrue(lastResult.contains("Empty: true"));
    }

    @And("the queue should contain {string} and {string}")
    public void theQueueShouldContainAnd(String person1, String person2) {
        List<Person> people = queueService.listQueue();
        assertTrue(people.stream().anyMatch(p -> p.name().equals(person1)));
        assertTrue(people.stream().anyMatch(p -> p.name().equals(person2)));
    }
}