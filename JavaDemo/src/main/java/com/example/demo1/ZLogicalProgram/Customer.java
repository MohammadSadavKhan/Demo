package com.example.demo1.ZLogicalProgram;

import java.util.List;

public class Customer {

	private int id;
	private String name;
	private String city;
	private List<Order> Orders;
	
	public Customer(int id, String name, String city, List<Order> orders) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		Orders = orders;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public List<Order> getOrders() {
		return Orders;
	}

	public void setOrders(List<Order> orders) {
		Orders = orders;
	}
}