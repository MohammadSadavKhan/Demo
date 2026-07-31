package com.example.demo1.inheritance;

class A2 {
	public void show() { 
		System.out.println("Show from class A2");
	}	
}

class B2 extends A2 {
	public void show() { 
		System.out.println("Show from class B2");
	}
	public void display() { 
		System.out.println("Display from class B2");
	}
}

class C2 extends A2 {
	public void show() { 
		System.out.println("Show from class C2");
	}
	public void display() { 
		System.out.println("Display from class C2");
	}
}

public class Demo4Hierarchical {

	public static void main(String[] args) {
		
		A2 a1 = new A2();
		a1.show();
		System.out.println("==========================");
		
		B2 b1 = new B2();
		b1.show();
		b1.display();
		System.out.println("==========================");
		
		C2 c1 = new C2();
		c1.show();
		c1.display();
		System.out.println("==========================");
		
		A2 a2 = new B2();
		a2.show();
		System.out.println("==========================");
		
		A2 a3 = new C2();
		a3.show();
		System.out.println("==========================");
	}
}