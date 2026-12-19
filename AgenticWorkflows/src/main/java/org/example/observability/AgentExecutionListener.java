package org.example.observability;

import java.util.concurrent.atomic.AtomicInteger;

import dev.langchain4j.agentic.observability.AgentInvocationError;
import dev.langchain4j.agentic.observability.AgentListener;
import dev.langchain4j.agentic.observability.AgentRequest;
import dev.langchain4j.agentic.observability.AgentResponse;

public class AgentExecutionListener implements AgentListener {

	private final AtomicInteger InvocationCount = new AtomicInteger(0);
	private final AtomicInteger SuccessCount =  new AtomicInteger(0);
	private final AtomicInteger FailureCount = new AtomicInteger(0);
	 @Override
	public void beforeAgentInvocation(AgentRequest request) {
		int count = InvocationCount.incrementAndGet();
        System.out.println("\n[AGENT START] " + request.agentName());
        System.out.println("Total invocations so far: " + count);
	}
	 @Override
	public void afterAgentInvocation(AgentResponse response) {
		int count = SuccessCount.incrementAndGet();
        System.out.println("\n[AGENT START] " + response.agentName());
        System.out.println("Total invocations so far: " + count);
	}
	  @Override
	    public void onAgentInvocationError(AgentInvocationError error)
	    {
		  FailureCount.incrementAndGet();
	        System.out.println("[AGENT ERROR] Execution failed.");
	    }
	    @Override
	    public boolean inheritedBySubagents() {
	        return true;
	    }
	    
	    public void printReport() {

	        System.out.println("\n========== AGENT REPORT ==========");

	        System.out.println("Total invocations: " + InvocationCount.get());

	        System.out.println("Successful invocations: " + SuccessCount.get());

	        System.out.println("Failed invocations: " + FailureCount.get());

	        System.out.println("==================================");
	    }


	
}
