package org.example.Human_in_loop;

import java.util.Scanner;

import org.example.modelconfig;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.planner.AgenticService;
import dev.langchain4j.model.chat.ChatModel;

public class HumanApproval {

	public static void main(String[] args) {
		
		ChatModel model = modelconfig.getChatModel();
		
		RefundReviewAgent ReviewAgent = AgenticServices.agentBuilder(RefundReviewAgent.class)
				                        .chatModel(model)
				                        .build();
		
		RefundService service = new RefundService();
		
		int orderid=101;
		int days=8;
		boolean damaged=false;
		 
		Refund_Decision decision=ReviewAgent.RefundReview(days,damaged);
		
		System.out.println("Agent Decision : "+decision);
		
		Scanner scanner = new Scanner(System.in);
		
		boolean eligible = damaged && days<=7 && days >0;
		
		if(!eligible && decision != Refund_Decision.ELIGIBLE) {
			System.out.println("refund not eligible");
			scanner.close();
			return;
		}
		System.out.println("pls provide refund approval (yes/No");
		
		String approval = scanner.nextLine();
		
		if(approval.equalsIgnoreCase("yes")) {
			service.ProcessRefund(orderid);
		}
		else {
			service.RejectRefund(orderid);
		}
        scanner.close();
	}

}
