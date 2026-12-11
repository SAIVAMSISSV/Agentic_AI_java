package org.example;

import dev.langchain4j.agentic.AgenticServices;

public class App 
{
    public static void main( String[] args )
    {
    	TravelAdviser travelAgent = AgenticServices.agentBuilder(TravelAdviser.class)
        		.chatModel(modelconfig.getChatModel())
        		.build();
    	  String travelPlan = travelAgent.planTrip("Bengaluru", 100000, 5);
          System.out.println(travelPlan);
    }
}
