package org.example.Parallerlflow;


import java.util.concurrent.Executors;
import java.util.Map;
import java.util.concurrent.ExecutorService;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;

public class ParallerlDemoApp {

	public static void main(String[] args) {
           ChatModel model = modelconfig.getChatModel();
           
           PricingAgent priceagent = AgenticServices.agentBuilder(PricingAgent.class)
        		                     .chatModel(model)
        		                     .build();
           QualityAgent qualityagent = AgenticServices.agentBuilder(QualityAgent.class)
        		                       .chatModel(model)
        		                       .build();
           SentimentAgent sentimentagent = AgenticServices.agentBuilder(SentimentAgent.class)
        		                           .chatModel(model)
        		                           .build();
           
           try(var executor =Executors.newFixedThreadPool(3)){
        	   var parallerlflow = AgenticServices.parallelBuilder()
        			           .subAgents(sentimentagent,
        			        		   qualityagent,
        			        		   priceagent)
        			           .executor(executor)
        			           .outputKey("report")
        			           .output(scope->{
        			        	   String sentiment= scope.readState("sentiment","");
        			        	   String quality = scope.readState("quality","");
        			        	   String price = scope.readState("pricing","");
        			        		
        			        	   return """
        			        	   		SENTIMENT:%s
        			        	   		Quality:%s
        			        	   		Pricing:%s
        			        	   		""".formatted(sentiment,
        			        	   				       quality,
        			        	   				    price);
        			           }).build();
        	    String reviews = """
                        The laptop performance is excellent.
                        Battery life is disappointing.
                        Display quality is amazing.
                        The price is slightly expensive.
                        Build quality is very good.
                        Overall, I am happy with the purchase.
                        """;
                long start = System.currentTimeMillis();
                Object result =  parallerlflow.invoke(Map.of("reviews",reviews));
                System.out.println(result);
                long end = System.currentTimeMillis();
                System.out.println("Time taken: " + (end - start) + " ms");
           }
           
	}

}
