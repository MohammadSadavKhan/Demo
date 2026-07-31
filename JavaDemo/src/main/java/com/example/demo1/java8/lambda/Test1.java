package com.example.demo1.java8.lambda;

interface Shape1 {
	public void draw();
}

public class Test1 {

	public static void main(String[] args) {

		Shape1 rectangle = () -> System.out.println("Rectangle class :: draw() method");
		rectangle.draw();
		
		Shape1 square = () -> System.out.println("Square class :: draw() method");
		square.draw();
		
		Shape1 circle = () -> System.out.println("Circle class :: draw() method");
		circle.draw();
	}
}