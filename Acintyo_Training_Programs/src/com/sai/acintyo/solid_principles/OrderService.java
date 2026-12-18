package com.sai.acintyo.solid_principles;

public class OrderService {
	
	private IPayment payment;
	private INotification notify;
	
	public OrderService(IPayment payment, INotification notify) {
		this.payment = payment;
		this.notify = notify;
	}
	
	public boolean processOrder(Order order) {
		
		System.out.println("\nProcessing Order..");
		System.out.println(order);
		
		boolean status = payment.pay(order.getAmount());
		if(status) {
			System.out.println("Order Successfull..!");

			notify.sendNotification(order.getCustomerName());
			
			System.out.println("\nOrder processing completed..!");
			
			if(payment instanceof UPI) {
				((UPI) payment).cashback(order.getAmount());
			}
			
			return true;
		}else {
			System.out.println("Payment Failed");
			
			return false;
		}
	}
	
}
