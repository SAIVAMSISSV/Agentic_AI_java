package org.example.Supervisorflow;

import java.util.Scanner;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.supervisor.SupervisorResponseStrategy;
import dev.langchain4j.model.chat.ChatModel;

public class LaunchSupervisor {

	public static void main(String[] args) {
	
		 ChatModel model = modelconfig.getChatModel();
		 
		 FlightAgent flightAgent = AgenticServices.agentBuilder(FlightAgent.class)
				                   .chatModel(model)
				                   .tools(new Flighttool())
				                   .build();
		 HotelAgent hotelAgent =  AgenticServices.agentBuilder(HotelAgent.class)
				                  .chatModel(model)
				                  .tools(new HotelTool())
				                  .build();
		 
		 BudjectAgent budjectAgent =  AgenticServices.agentBuilder(BudjectAgent.class)
				                      .chatModel(model)
				                      .tools(new BudjectTool())
				                      .build();
		 TravelSupervisor supervisor =  AgenticServices.supervisorBuilder(TravelSupervisor.class)
		              .chatModel(model)
		              .subAgents(
		            		  flightAgent,
		            		  hotelAgent,
		            		  budjectAgent
		            		  )
		              .maxAgentsInvocations(10)
		              .responseStrategy(SupervisorResponseStrategy.SUMMARY)
		              .build();
		              
		  Scanner SC = new Scanner(System.in);
		  System.out.println("===== AI TRAVEL PLANNER =====");

	      System.out.println("Type exit to terminate.");
	      while (true) {

	            System.out.print("\nUser: ");

	            String request = SC.nextLine();

	            if (request.equalsIgnoreCase("exit")) {
	                break;
	            }

	            // One call starts the complete agentic system.
	            //
	            // The supervisor may invoke one, multiple,
	            // or repeatedly invoke specialist agents.

	            String result = supervisor.plan(request);

	            System.out.println("\n===== TRAVEL RESPONSE =====");

	            System.out.println(result);
	        }

	        SC.close();
	        
	    }
			  
				 
				                   

	}


