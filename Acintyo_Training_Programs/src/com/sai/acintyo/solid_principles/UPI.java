package com.sai.acintyo.solid_principles;

public class UPI implements IPayment,ICashback{

	@Override
	public void cashback(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Congratulations.! You Received: "+(amount*0.01)+" as Cashback..!");
	}

	@Override
	public boolean pay(double amount) {
		System.out.println("\nProcessing Payment using UPI");
		System.out.println("Payment Completed...");
		System.out.println("Amount Recieved : "+amount);
		return true;
	}

}
