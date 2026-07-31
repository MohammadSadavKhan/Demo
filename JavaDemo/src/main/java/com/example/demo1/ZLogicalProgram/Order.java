package com.example.demo1.ZLogicalProgram;

import java.util.List;

public class Order {

	private int id;
	private String plateformName;
	private List<Product> products;
	
	public Order(int id, String plateformName, List<Product> products) {
		super();
		this.id = id;
		this.plateformName = plateformName;
		this.products = products;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPlateformName() {
		return plateformName;
	}

	public void setPlateformName(String plateformName) {
		this.plateformName = plateformName;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}
}