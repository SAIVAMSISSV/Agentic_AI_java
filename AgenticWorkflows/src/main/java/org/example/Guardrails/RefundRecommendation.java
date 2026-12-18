package org.example.Guardrails;

public record RefundRecommendation( 
     Boolean approved,
     int refundamount,
     String reason
     ) {
	
}
	
