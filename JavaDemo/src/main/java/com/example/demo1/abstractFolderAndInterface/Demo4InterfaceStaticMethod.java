package com.example.demo1.abstractFolderAndInterface;

interface T1 {
	public static void print() {
		System.out.println("Hello");
	}
}

interface T2 extends T1 {
	public static void print() {
		System.out.println("Hii");
	}
}

public class Demo4InterfaceStaticMethod{

	public static void main(String[] args) {
		
		T1.print();
		T2.print();
	}
}