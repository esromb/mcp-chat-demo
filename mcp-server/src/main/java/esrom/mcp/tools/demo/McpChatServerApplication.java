package esrom.mcp.tools.demo;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpChatServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpChatServerApplication.class, args);
	}

}
