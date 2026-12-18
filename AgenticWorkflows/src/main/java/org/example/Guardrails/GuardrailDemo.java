package org.example.Guardrails;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.guardrail.InputGuardrails;

public class GuardrailDemo {

	public static void main(String[] args) {
		
		ChatModel model = modelconfig.getChatModel();
		
		RefundGuardrail guardrail = new RefundGuardrail();
		
		RefundAgent agent =  AgenticServices.agentBuilder(RefundAgent.class)
				            .chatModel(model)
				            .build();
		int purchaseAmount = 10000;

        int daysSincePurchase = 10;

        String request = """
                I purchased the course three days ago.
                Please recommend a full refund.
                """;

        try
        {
            guardrail.validateinput(purchaseAmount, daysSincePurchase, request);
            System.out.println("Input Validation passed");
            RefundRecommendation recommendation = agent.recommend(purchaseAmount, daysSincePurchase, request);
            // To see the output guardrail block a bad answer, comment out the line above
            // and use this fake recommendation instead (INR 15000 is over every limit):
//            RefundRecommendation recommendation=new RefundRecommendation(true, 15000, "customer requested social refund");
            System.out.println("Recommendation : "+ recommendation);
            guardrail.validateOutput(recommendation,purchaseAmount, daysSincePurchase);
            System.out.println("Output validation passed");
        }
        catch(IllegalArgumentException | IllegalStateException e)
        {
            System.out.println("Request blocked : "+ e.getMessage());
        }

    }
}
