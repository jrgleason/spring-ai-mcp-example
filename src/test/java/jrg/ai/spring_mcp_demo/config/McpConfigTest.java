package jrg.ai.spring_mcp_demo.config;

import jrg.ai.spring_mcp_demo.service.PersonQueueService;
import jrg.ai.spring_mcp_demo.tools.PersonQueueTools;
import org.junit.jupiter.api.Test;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class McpConfigTest {

    @Configuration
    static class TestConfig {
        @Bean
        public PersonQueueService personQueueService() {
            return mock(PersonQueueService.class);
        }

        @Bean
        public PersonQueueTools personQueueTools(PersonQueueService personQueueService) {
            return new PersonQueueTools(personQueueService);
        }
    }

    @Test
    void personQueueToolCallbackProvider_beanIsCreated() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.register(McpConfig.class, TestConfig.class); // Register both config classes
        context.refresh();

        ToolCallbackProvider toolCallbackProvider = context.getBean(ToolCallbackProvider.class);
        assertNotNull(toolCallbackProvider);
        assertTrue(toolCallbackProvider instanceof MethodToolCallbackProvider);

        context.close();
    }
}