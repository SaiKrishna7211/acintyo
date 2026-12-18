package com.sai.acintyo.solid_principles;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
	
	List<Order> orders = new ArrayList<>();
	
	public void addOrder(Order order) {
		this.orders.add(order);
		System.out.println("Order Completed");
	}
	
	public void displayAllOrders() {
		System.out.println("\nAll Orders:");
		for(Order order : orders) {
			System.out.println(order);
		}
	}
}
