package com.sai.acintyo.solid_principles;

public class DebitCard implements IPayment{

	@Override
	public boolean pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("\nProcessing Payment using Debit Card");
		System.out.println("Payment Completed...");
		System.out.println("Amount Recieved : "+amount);
		return true;
	}

}
