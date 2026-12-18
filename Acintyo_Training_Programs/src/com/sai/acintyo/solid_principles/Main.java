package com.sai.acintyo.solid_principles;

public class Main {
	
	public static void main(String[] args) {
		OrderManager manager = new OrderManager();
		while(true) {
			int id = Integer.parseInt(IO.readln("Enter Order ID : "));
			String name = IO.readln("Enter Customer Name : ");
			double amt = Double.parseDouble(IO.readln("Enter Order Amount :"));
			
			Order order1 = new Order(id, name, amt);
			
			IPayment payment = new UPI();
			INotification notification = new EmailNotification();
			OrderService service = new OrderService(payment, notification);
			
			boolean success = service.processOrder(order1);
			if(success) {
				manager.addOrder(order1);
			}else {
				System.err.println("\nOrder Failed");
				System.out.println("\nDeducted money will be refunded in 3-5 working Days..!");
			}
			
			String str = IO.readln("\nDo you want to continue(yes/no) : ");
			
			if(str.toLowerCase().equals("no")) {
				break;
			}
		}
		manager.displayAllOrders();
		
	}
}
