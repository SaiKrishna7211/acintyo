package com.sai.acintyo.solid_principles;

public class SMSNotification implements INotification {

	@Override
	public void sendNotification(String name) {
		// TODO Auto-generated method stub
		System.out.println("\nSending SMS Notification");
		System.out.println("SMS sent successfully to "+name+"..!");

	}

}
