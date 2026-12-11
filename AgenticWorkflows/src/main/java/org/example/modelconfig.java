package org.example;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class modelconfig {
	
	public static ChatModel getChatModel() {
		
		OpenAiChatModel model = OpenAiChatModel.builder()
				                .apiKey(System.getenv("OPENAI_API_KEY"))
				                .modelName("gpt-4o-mini")
				                .temperature(0.2)
				                .build();
		return model;
		
	}

}
