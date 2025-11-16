package org.example.ensetboot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import reactor.core.publisher.Flux;

import java.util.Arrays;

@Component
public class AIAgent {

    private ChatClient chatClient;

    public AIAgent(
            ChatClient.Builder builder,
            ChatMemory chatMemory,
            ToolCallbackProvider tools

    ) {
        Arrays.stream(tools.getToolCallbacks()).forEach( toolCallback -> {
            System.out.println("================================");
            System.out.println(toolCallback.getToolDefinition());
            System.out.println("================================");

        });
        this.chatClient = builder
                .defaultSystem("""
                        Vous ete un assinstant qui se charge de repondre au question des utilisateus en fonction du context fourni.
                        si aucun context n'est fourni , repond avec JE NE SAIS PAS
                        """)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                )
              .defaultToolCallbacks(tools)
                .build();
    }

    public String askAgent(String message) {
        return chatClient.prompt()
                .user(message)
                .call().content();
    }

}
