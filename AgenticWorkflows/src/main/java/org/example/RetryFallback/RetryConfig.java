package org.example.RetryFallback;

import java.time.Duration;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class RetryConfig {
    
	public static ChatModel primaryModel() {
		System.out.println("inside primary");
		return OpenAiChatModel.builder()
				.apiKey(System.getenv("OPENAI_AI_APIKEY"))
				.modelName("gpt-4o")
				.temperature(0.5)
				.timeout(Duration.ofSeconds(30))
				.maxRetries(0)
				.build();
	}
	
	public static ChatModel SecondaryModel() {
		return OpenAiChatModel.builder()
				.apiKey(System.getenv("OPENAI_AI_APIKEY"))
				.modelName("gpt-4o")
				.temperature(0.5)
				.timeout(Duration.ofSeconds(30))
				.maxRetries(0)
				.build();
	}
}
