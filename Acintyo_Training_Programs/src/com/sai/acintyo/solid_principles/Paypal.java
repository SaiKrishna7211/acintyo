package com.sai.acintyo.solid_principles;

public class Paypal implements IPayment{

	@Override
	public boolean pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("\nProcessing Payment using Paypal");
		System.out.println("Payment Completed...");
		System.out.println("Amount Recieved : "+amount);
		return true;
	}

}
