package org.example.Conditionalflow;

import java.util.Map;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.model.chat.ChatModel;

public class ConditionalFlow_app {
	
	public static void main(String args[]) {
    
	ChatModel model = modelconfig.getChatModel();
	ClassificationAgent classificationAgent = AgenticServices.agentBuilder(ClassificationAgent.class)
			                                  .chatModel(model)
			                                  .build();
    
	RefundAgent refundAgent = AgenticServices.agentBuilder(RefundAgent.class)
			                  .chatModel(model)
			                  .build();
	TechnicalAgent technicalAgent = AgenticServices.agentBuilder(TechnicalAgent.class)
			                        .chatModel(model)
			                        .build();
	GeneralAgent generalAgent = AgenticServices.agentBuilder(GeneralAgent.class)
			                    .chatModel(model)
			                    .build();
	var conditionalflow = AgenticServices.conditionalBuilder()
			              .subAgents(
			                scope->scope.readState("category",Category.GENERAL)==Category.REFUND,refundAgent)
			              .subAgents(
			            	scope->scope.readState("categoty",Category.GENERAL)==Category.TECHNICAL,technicalAgent)
			              .subAgents(
			                scope->scope.readState("category",Category.GENERAL)==Category.GENERAL,generalAgent)
			              .build();
	var finalflow = AgenticServices.sequenceBuilder()
			        .subAgents(classificationAgent,
			        		conditionalflow
			        		    )
			        .outputKey("response")
			        .build();
	System.out.println(finalflow);
	 String request="my laptop is not working, how to claim refund";
	 Object results = finalflow.invoke(Map.of("request",request));
	 System.out.println(results);
	 
	}
}
