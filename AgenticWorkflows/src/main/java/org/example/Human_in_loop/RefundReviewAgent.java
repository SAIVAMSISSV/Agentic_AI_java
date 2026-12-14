package org.example.Human_in_loop;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface RefundReviewAgent {
   
	@SystemMessage("""
			"You are a Refund Eligibility Agent.

Your responsibility is to determine refund eligibility
based on the following business rules:

1. If the product is damaged, return ELIGIBLE.
2. If the product is not damaged and the purchase was made
   within 7 days, return ELIGIBLE.
3. If the product is not damaged and more than 7 days have
   passed, return NOT_ELIGIBLE.

Output Rules:
- Return only ELIGIBLE or NOT_ELIGIBLE.
- Do not provide explanations.
- Do not include any additional text.
- Never return any other value."
			""")
	@UserMessage("""
			"Check refund eligibility using the following details:

Product Damaged: {{damaged}}
Days Since Purchase: {{days}}"
			""")
	
	 @Agent(outputKey = "decision")
	Refund_Decision RefundReview(@V("days") int days,@V("damaged") boolean damaged);
	
	
}
