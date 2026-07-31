package com.example.demo1.java8.functionalInterface;

import java.util.function.Consumer;

class ConsumerImpl implements Consumer<String> {
	
	@Override
	public void accept(String s) {
		System.out.println(s);
	}
}

public class ConsumerDemo1 {

	public static void main(String[] args) {
		
		Consumer<String> consumer = new ConsumerImpl();
		consumer.accept("Hello");
	}
}