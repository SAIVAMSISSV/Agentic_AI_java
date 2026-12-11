package org.example;

import org.example.tools.SupportingTools;

import dev.langchain4j.agentic.AgenticServices;

public class CustomerSupportApp {

	public static void main(String[] args) {
		
		CustomerSupportAgent SupportAgent = AgenticServices.agentBuilder(CustomerSupportAgent.class)
				                            .chatModel(modelconfig.getChatModel())
				                            .tools(new SupportingTools())
				                            .build();
		
		String result = SupportAgent.investigate("provide oderid 102 details");	
		
		System.out.println(result);
				                           

	}

}
