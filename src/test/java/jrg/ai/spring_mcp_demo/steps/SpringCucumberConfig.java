package jrg.ai.spring_mcp_demo.steps;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@CucumberContextConfiguration
@SpringBootTest(classes = jrg.ai.spring_mcp_demo.SpringMcpDemoApplication.class)
@TestPropertySource(properties = {
    "spring.ai.mcp.server.enabled=false", // Disable MCP server for tests
    "logging.level.jrg.ai.spring_mcp_demo=DEBUG"
})
public class SpringCucumberConfig {
}