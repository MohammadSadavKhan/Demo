package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Customer → Orders → Products
// Get all product names of customers whose city is "Delhi"
public class Test113 {

	public static void main(String[] args) {
		
		List<Customer> customers = new ArrayList<Customer>();
		
		customers.add(new Customer(1, "Sadav", "Delhi", 
				Arrays.asList(new Order(1, "Amazone", Arrays.asList(
						new Product(1, "Book"), new Product(2, "Mobile"))),
							new Order(2, "Flipkart", Arrays.asList(new Product(3, "Laptop"),
									new Product(4, "crocs"))))));
		
		customers.add(new Customer(1, "Ashok", "Bangalore", 
				Arrays.asList(new Order(2, "Meesho", Arrays.asList(
						new Product(5, "Pan"), new Product(6, "Trimmer"))),
							new Order(3, "Myntra", Arrays.asList(new Product(7, "Suit"),
									new Product(8, "Makeup"))))));
		
		List<String> products = customers.stream().filter(c -> c.getCity().equals("Delhi"))
									.flatMap(o -> o.getOrders().stream())
										.flatMap(p -> p.getProducts().stream())
											.map(pn -> pn.getName())
												.collect(Collectors.toList());
		
		System.out.println(products);
	}
}