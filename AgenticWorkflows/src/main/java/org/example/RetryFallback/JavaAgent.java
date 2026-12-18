package org.example.RetryFallback;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface JavaAgent {
	 @SystemMessage("""
	            You are a helpful Java programming assistant.

	            Provide simple and accurate explanations.

	            Include examples when necessary.
	            """)
	    @UserMessage("{{question}}")
	    @Agent(
	            description = "Answers Java programming questions",
	            outputKey = "answer"
	    )

	    String answer(@V("question") String question);
}
