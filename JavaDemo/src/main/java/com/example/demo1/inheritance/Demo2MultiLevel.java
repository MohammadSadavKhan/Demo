package com.example.demo1.inheritance;

class Food {

	public void order() {
		System.out.println("Please order any food.");
	}
}

class Pizza extends Food {
	
	public void order() {
		System.out.println("Please order one pizza.");
	}

	public void show() {
		System.out.println("All type of pizza list.");
	}
}

class CocaCola extends Pizza {
	
	public void order() {
		System.out.println("Please order one glass cocacola.");
	}

	public void show() {
		System.out.println("Show CocaCola prize.");
	}
}

public class Demo2MultiLevel {

	public static void main(String[] args) {
		
		Food f1 = new Food();
		f1.order();
		System.out.println("============================");
		
		Pizza p1 = new Pizza();
		p1.order();
		p1.show();
		System.out.println("============================");
		
		Food f2 = new Pizza();
		f2.order();
		System.out.println("============================");
		
		CocaCola c1 = new CocaCola();
		c1.order();
		c1.show();
		System.out.println("============================");
		
		Food f3 = new CocaCola();
		f3.order();
		System.out.println("============================");
		
		Pizza p2 = new CocaCola();
		p2.order();
		p2.show();
		System.out.println("============================");
	}
}