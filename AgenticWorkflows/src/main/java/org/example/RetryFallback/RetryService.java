package org.example.RetryFallback;

public class RetryService {
   
	public JavaAgent PrimaryAgent;
	public JavaAgent SecondaryAgent;
	
	public RetryService(JavaAgent PrimaryAgent,JavaAgent SecondaryAgent) {
		this.PrimaryAgent=PrimaryAgent;
		this.SecondaryAgent=SecondaryAgent;
	}
	
	public String answer(String question) {
		
		if(question.isBlank() || question.isEmpty())
			throw new IllegalArgumentException("Empty input");
		
		try {
			return RetryExecutor.execute(()->PrimaryAgent.answer(question), 3);
			
			
		}catch (RuntimeException primaryError) {
            if (Thread.currentThread().isInterrupted()) {

                throw primaryError;
            }

            System.out.println("[PRIMARY] Agent execution failed.");
            System.out.println("[FALLBACK]Switching to fallback agent");
            try {
                return SecondaryAgent.answer(question);
            } catch (RuntimeException fallbackError) {
                if (Thread.currentThread().isInterrupted()) {
                    throw fallbackError;
                }
                System.out.println("[FALLBACK] Agent execution failed.");
                return """
                        The AI service is temporarily unavailable.
                        Please try again later.
                        """;

            }
        }
	}
}
