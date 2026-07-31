package com.example.demo1.java8.lambda;

interface Shape3 {
	public void draw();
}

public class Test3 {

	private static void print(Shape3 shape) {
		shape.draw();
	}
	
	public static void main(String[] args) {
		
		print(() -> System.out.println("Rectangle class :: draw() method"));
		print(() -> System.out.println("Square class :: draw() method"));
		print(() -> System.out.println("Circle class :: draw() method"));
	}
}