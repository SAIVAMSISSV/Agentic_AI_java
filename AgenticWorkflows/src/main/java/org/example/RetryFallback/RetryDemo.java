package org.example.RetryFallback;

import java.util.Scanner;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;

public class RetryDemo {

	public static void main(String[] args) {
		
		JavaAgent PrimaryAgent= AgenticServices.agentBuilder(JavaAgent.class)
				                 .chatModel(RetryConfig.primaryModel())
				                 .build();
		JavaAgent FallbackAgent = AgenticServices.agentBuilder(JavaAgent.class)
                .chatModel(RetryConfig.SecondaryModel())
                .build();
        
		RetryService service=new RetryService(PrimaryAgent, FallbackAgent);

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("\nUser: ");

            String question = scanner.nextLine();

            if (question.equalsIgnoreCase("exit")) {
                break;
            }

            String response = service.answer(question);

            System.out.println(
                    "\nAssistant: " + response
            );
        }

        scanner.close();
    }
	}


