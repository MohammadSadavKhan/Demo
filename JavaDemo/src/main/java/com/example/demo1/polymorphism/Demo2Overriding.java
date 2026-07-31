package com.example.demo1.polymorphism;

class Animal {
	public void place() {
		System.out.println("Animals live on earth.");
	}
}

class Dog extends Animal {
	public void place() {
		System.out.println("Dog lives in kennel.");
	}
}

class Horse extends Animal {
	public void place() {
		System.out.println("Horse lives in stable.");
	}
}

class Rabbit extends Animal {
	public void place() {
		System.out.println("Rabbit lives in burrow.");
	}
}

public class Demo2Overriding {
	
	public static void main(String[] args) {
		
		Animal a = new Animal();
		a.place();
		System.out.println("============================");
		
		Dog d = new Dog();
		d.place();
		System.out.println("============================");
		
		Horse h = new Horse();
		h.place();
		System.out.println("============================");
		
		Rabbit r = new Rabbit();
		r.place();
		System.out.println("============================");
		
		a = new Dog();
		a.place();
		System.out.println("============================");
		
		a = new Horse();
		a.place();
		System.out.println("============================");

		a = new Rabbit();
		a.place();
		System.out.println("============================");
	}
}