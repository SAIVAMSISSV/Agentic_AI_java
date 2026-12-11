package org.example.sequenceflow;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;

public class ContentGenerator {

	public static void main(String[] args) {
		
		ChatModel model = modelconfig.getChatModel();
		
		ResearchAgent researchagent = AgenticServices.agentBuilder(ResearchAgent.class)
				                      .chatModel(model)
				                      .build();
		
		ContentWriter writeragent = AgenticServices.agentBuilder(ContentWriter.class)
				                    .chatModel(model)
				                    .build();
		
		ContentReviewer revieweragent = AgenticServices.agentBuilder(ContentReviewer.class)
				                        .chatModel(model)
				                        .build();
		
		ContentWorkflow workflow = AgenticServices.sequenceBuilder(ContentWorkflow.class)
				                   .subAgents(researchagent,
				                		   writeragent,
				                		   revieweragent)
				                   .outputKey("finalContent")
				                   .build();
		
		 String finalContent = workflow.generate("AI Agents vs Agentic AI", "Java developers");
	     System.out.println(finalContent);

	}

}
