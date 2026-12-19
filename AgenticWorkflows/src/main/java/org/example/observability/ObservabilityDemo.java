package org.example.observability;

import java.util.Map;

import org.example.modelconfig;
import org.example.sequenceflow.ContentReviewer;
import org.example.sequenceflow.ContentWriter;
import org.example.sequenceflow.ResearchAgent;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;

public class ObservabilityDemo {

	public static void main(String[] args) {
		 ChatModel model = modelconfig.getChatModel();
	        AgentExecutionListener listener = new AgentExecutionListener();
	        ResearchAgent researcher = AgenticServices
	                .agentBuilder(ResearchAgent.class)
	                .chatModel(model)
	                .listener(listener)
	                .build();

	        ContentWriter writer = AgenticServices
	                .agentBuilder(ContentWriter.class)
	                .chatModel(model)
	                .listener(listener)
	                .build();


	        ContentReviewer reviewer = AgenticServices
	                .agentBuilder(ContentReviewer.class)
	                .chatModel(model)
	                .listener(listener)
	                .build();

	        var workflow=AgenticServices.sequenceBuilder()
	                .subAgents(
	                        researcher,
	                        writer,
	                        reviewer
	                )
	                .outputKey("finalContent")

	                .build();

	        try
	        {
	            Object result = workflow.invoke(Map.of(
	                    "topic", "Agentic AI with java",
	                    "audience", "Java Developers"
	            ));
	            System.out.println("Final Content "+ result);
	        }
	        finally
	        {
	            listener.printReport();
	        }

	}

}
