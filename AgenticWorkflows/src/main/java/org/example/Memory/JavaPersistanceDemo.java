package org.example.Memory;

import java.util.Scanner;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;

public class JavaPersistanceDemo {

	public static void main(String[] args) {
		ChatModel model = modelconfig.getChatModel();
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter conversation ID: ");

	        String conversationId = scanner.nextLine();
	        FileChatMemoryStore store = new FileChatMemoryStore();
		
		
		
		
		var memory = MessageWindowChatMemory.builder()
		.id(conversationId)
		.chatMemoryStore(store)
		.maxMessages(20)
		.build();
		PersonalAssistant Assistant = AgenticServices.agentBuilder(PersonalAssistant.class)
                .chatModel(model)
                .chatMemory(memory)
                .build();
		
		 while (true) {

	            System.out.print("\nUser: ");

	            String message = scanner.nextLine();

	            if (message.equalsIgnoreCase("exit")) {
	                break;
	            }

	            // Allow the user to clear the current conversation.

	            if (message.equalsIgnoreCase("clear")) {

	                memory.clear();

	                System.out.println("Memory cleared.");

	                continue;
	            }

	            String response = Assistant.chat(message);

	            System.out.println("Assistant: " + response);
	        }

	        scanner.close();
	    }

	}


