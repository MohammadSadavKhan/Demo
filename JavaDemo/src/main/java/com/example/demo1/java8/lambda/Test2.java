package com.example.demo1.java8.lambda;

interface Shape2 {
	public void draw();
}

public class Test2 {

	private static void print(Shape2 shape2) {
		shape2.draw();
	}
	
	public static void main(String[] args) {
		 
		Shape2 rectangle = () -> System.out.println("Rectangle class :: draw() method");
		
		Shape2 square = () -> System.out.println("Square class :: draw() method");
		
		Shape2 circle = () -> System.out.println("Circle class :: draw() method");
		
		print(rectangle);
		print(square);
		print(circle);
	}
}