package com.sai.acintyo.solid_principles;

public class EmailNotification implements INotification{

	@Override
	public void sendNotification(String name) {
		// TODO Auto-generated method stub
		System.out.println("\nSending Email Notification");
		System.out.println("Email sent successfully "+name+"..!");
	}

}
