package com.sai.acintyo.solid_principles;

public class CreditCard implements IPayment {

	@Override
	public boolean pay(double amount) {
		System.out.println("\nProcessing Payment using Credit Card");
		System.out.println("Payment Completed...");
		System.out.println("Amount Recieved : "+amount);
		return true;
	}

}
