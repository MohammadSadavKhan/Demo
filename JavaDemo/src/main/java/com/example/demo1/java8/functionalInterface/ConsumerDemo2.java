package com.example.demo1.java8.functionalInterface;

import java.util.function.Consumer;

public class ConsumerDemo2 {

	public static void main(String[] args) {
		
		Consumer<String> c = (s) -> System.out.println(s);
		
		c.accept("Hello Again");
	}
}