package com.example.demo1.abstractFolderAndInterface;

interface I1 {

//	public, static and final
	final int a=10;

//	public and abstract
    void display();
}

class TestClass implements I1 {

	public void display() { 
      System.out.println("Geek"); 
    }
}

public class Demo1Interface {

	public static void main(String[] args) {
		
		TestClass t = new TestClass();
        t.display();
        System.out.println(t.a);
        System.out.println(I1.a);
	}
}