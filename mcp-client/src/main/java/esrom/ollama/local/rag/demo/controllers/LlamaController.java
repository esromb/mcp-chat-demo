package esrom.ollama.local.rag.demo.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class LlamaController {

    private final ChatClient chatClient;

    public LlamaController(ChatClient.Builder builder, ToolCallbackProvider syncMcpToolCallbackProvider) {
        this.chatClient = builder.defaultTools(syncMcpToolCallbackProvider).build();
    }

    @PostMapping
    public String chat(@RequestBody String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
