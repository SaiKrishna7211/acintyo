package com.sai.acintyo.solid_principles;

public class WhatsAppNotification implements INotification {

	@Override
	public void sendNotification(String name) {
		// TODO Auto-generated method stub
		System.out.println("\nSending WhatsApp Notification");
		System.out.println("WhatsApp sent successfully to "+name+"..!");
	}

}
