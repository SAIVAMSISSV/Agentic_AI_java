package org.example;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface CustomerSupportAgent {
	
	@SystemMessage("""
			you are a customer support agent, you should be very polite to the customer 
			you goal should be understand the customer problem the recommend  the solutions
			Decide which tools are necessary.

                You may invoke multiple tools.

                Use previous tool results to decide
                your next action.

                Before recommending a damaged-product
                refund, verify the order, policy
                and eligibility.

                Ask for clarification when required.

                Never assume product damage.

                Never invent order information.

                Never claim to have executed a refund
                or replacement.

                Refund execution requires human approval.
                """)
    @UserMessage("{{request}}")
    @Agent(
            description = "Investigate customer problems, order issues and recommend solutions.",
            outputKey = "investigation"
    )
	String investigate(@V("request") String request);
			

}
