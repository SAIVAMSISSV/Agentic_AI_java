package org.example.loopflow;

import java.util.Map;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;

public class LoopApp {

	public static void main(String[] args) {
		
		ChatModel model = modelconfig.getChatModel();
		
		EvaluatorAgent evaluatorAgent = AgenticServices.agentBuilder(EvaluatorAgent.class)
				                        .chatModel(model)
				                        .build();
		ImproverAgent improverAgent = AgenticServices.agentBuilder(ImproverAgent.class)
				                      .chatModel(model)
				                      .build();
		WriterAgent writerAgent = AgenticServices.agentBuilder(WriterAgent.class)
				                  .chatModel(model)
				                  .build();
		var loopflow = AgenticServices.loopBuilder()
				       .subAgents(
				    		   evaluatorAgent,
				    		   improverAgent
				    		   )
				       .maxIterations(3)
				       .exitCondition(
				    		   scope->{ double score =
			                            scope.readState("score", 0.0);
				    		   System.out.println("currentscore "+score);
				    		   return score>=8.0;
				    		   })
				       .outputKey("article")
				       .build();
		
		var workflow= AgenticServices.sequenceBuilder()
	               .subAgents(writerAgent, loopflow, evaluatorAgent)
	               .output(scope -> {

	                   String article =
	                           scope.readState("article", "");

	                   double score =
	                           scope.readState("score", 0.0);

	                   String status = score >= 8.0
	                           ? "Quality threshold achieved"
	                           : "Below quality threshold";

	                   return """
	                            Final score: %.1f

	                            Status: %s

	                            Article:
	                            %s
	                            """.formatted(
	                           score,
	                           status,
	                           article
	                   );
	               })

	               .outputKey("finalReport")
	               .build();


	       Object result=workflow.invoke(Map.of("topic", "who is saivamsisathuluri"));
	        System.out.println(result);


				    		   

	}

}
