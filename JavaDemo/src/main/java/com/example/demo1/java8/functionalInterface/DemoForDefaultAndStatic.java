package com.example.demo1.java8.functionalInterface;

interface DefaultAndStatic {
	
	public void show(String mes);
	
	default void m1() {
		System.out.println("Call default method from interface...");
	}
	
	static void m2( ) {
		System.out.println("Call static method from interface...");
	}
}

public class DemoForDefaultAndStatic {

	public void show(String mes) {
		System.out.println(mes);
	}
	
	public void m1() {
		System.out.println("Call m1 method from Demo1");
	}
	
	public void m2() {
		System.out.println("Call m2 method from Demo1");
	}
	
	public static void main(String[] args) {
		
		DefaultAndStatic ds = (s) -> System.out.println(s);
		ds.show("Hello all");
		ds.m1();
		DefaultAndStatic.m2();
		System.out.println("========================================");
		
		DemoForDefaultAndStatic d1 = new DemoForDefaultAndStatic();
		d1.show("Call show method from Demo1");
		
		d1.m1();
		d1.m2();
		DefaultAndStatic.m2();
	}
}