package com.example.demo1.abstractFolderAndInterface;

//Implement multiple inheritance.

interface A {
	public void display();
}

interface B {
	public void display();
}

public class Demo3Interface implements A, B {

	public void display() {
		System.out.println("Display method implemented !!!!!");
	}
	
	public static void main(String[] args) {
		
		Demo3Interface d = new Demo3Interface();
		d.display();
	}
}