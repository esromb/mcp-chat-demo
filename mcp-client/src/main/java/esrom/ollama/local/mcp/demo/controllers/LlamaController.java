package esrom.ollama.local.mcp.demo.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class LlamaController {

    private final ChatClient chatClient;

    public LlamaController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping
    public String chat(@RequestBody String prompt ) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
