package com.example.demo1.inheritance;

class A {
	
	public void display() {
		System.out.println("Display from class A");
	}
}

class B extends A {
	
	public void display() {
		System.out.println("Display from class B");
	}
	
	public void show() {
		System.out.println("Show from class B");
	}
}

public class Demo1SingleLevel {

	public static void main(String[] args) {
		
		A a1 = new A();
		a1.display();
		System.out.println("==============================");
		
		B b1 = new B();
		b1.display();
		b1.show();
		System.out.println("==============================");
		
		A a2 = new B();
		a2.display();
//		a2.show();
		System.out.println("==============================");
		
/*		B b2 = (B) new A();
		b2.display();
		b2.show();
		System.out.println("=============================="); */ 
	}
}