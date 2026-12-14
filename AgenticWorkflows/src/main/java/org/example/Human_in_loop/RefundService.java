package org.example.Human_in_loop;

public class RefundService {
   
	public void ProcessRefund(int orderid) {
		System.out.println("Refund Procerssed for order :"+orderid);
	}
	public void RejectRefund(int orderid) {
		System.out.println("Refund got rejected by human id :"+orderid);
	}
}
