package jrg.ai.spring_mcp_demo.integration;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:features",
        glue = "jrg.ai.spring_mcp_demo.steps",
        plugin = {"pretty", "html:target/cucumber-reports"}
)
public class CucumberIntegrationTest {
}