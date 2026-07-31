package com.example.demo1.java8.lambda;

public class LambdaWithRunnableInterface {

	public static void main(String[] args) {
		
		Runnable runnable = () -> System.out.println("Called run method with lambda expression with runnable interface !!!");
		
		Thread t1 = new Thread(runnable);
		t1.start();
		
		Thread t2 = new Thread(() -> System.out.println("Called run method with lambda expression with thread class !!!"));
		t2.start();
	}
}