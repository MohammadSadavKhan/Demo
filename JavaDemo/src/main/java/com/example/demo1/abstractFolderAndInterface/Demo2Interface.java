package com.example.demo1.abstractFolderAndInterface;

interface Animal {
    void eat(); 
    abstract void sleep();
}

public class Demo2Interface implements Animal {

	@Override
	public void eat() {
		System.out.println("Dog eats food");
	}
	
	@Override
	public void sleep() {
		System.out.println("Dog sleeps");
	}
	
	public static void main(String[] args) {
		Demo2Interface d = new Demo2Interface();
		d.eat();
		d.sleep();
	}
}