package jrg.ai.spring_mcp_demo.config;

import jrg.ai.spring_mcp_demo.tools.PersonQueueTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

    @Bean
    public ToolCallbackProvider personQueueToolCallbackProvider(PersonQueueTools personQueueTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(personQueueTools)
                .build();
    }
}