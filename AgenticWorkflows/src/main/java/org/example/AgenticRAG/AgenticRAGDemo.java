package org.example.AgenticRAG;

import java.util.Scanner;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;

public class AgenticRAGDemo {

	public static void main(String[] args) {
		ChatModel model = modelconfig.getChatModel();
		
		KnowledgeBase knowledgeBase = new KnowledgeBase();
		
		KnowledgeSearchTool tool = new KnowledgeSearchTool(knowledgeBase);
		
		EducationalAssistant assistant = AgenticServices.agentBuilder(EducationalAssistant.class)
				                        .chatModel(model)
				                        .tools(tool)
				                        .build();
		
	   Scanner SC = new Scanner(System.in);
	   while(true) {
		   String req = SC.nextLine();
		   if(req.equalsIgnoreCase("exis")) {
			   SC.close();
			   break;
		   }
		  String result= assistant.answer(req);
		  System.out.println(result);
	   }
       SC.close();
	}

}
