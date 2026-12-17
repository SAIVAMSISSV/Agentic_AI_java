package org.example.Memory;

import java.util.Scanner;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;

public class MemoryDemo {

	public static void main(String[] args) {
		
		ChatModel model = modelconfig.getChatModel();
		
		PersonalAssistant Assistant =  AgenticServices.agentBuilder(PersonalAssistant.class)
				                       .chatModel(model)
				                       .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
				                       .build();
		
		Scanner SC = new Scanner(System.in);
		
		while(true) {
			
			String request = SC.nextLine();
			
			if(request.equalsIgnoreCase("exit")) {
				SC.close();
				break;
			}
			
		   System.out.println("Agent res is "+Assistant.chat(request));
	
			
		}
		
		SC.close();

	}

}
