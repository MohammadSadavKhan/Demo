package com.example.demo1.abstractFolderAndInterface;

interface D1 {
	public default void show() {
		System.out.println("Show");
	}
}

public class Demo5InterfaceDefaultMethod implements D1{

	public static void main(String[] args) {
		
		Demo5InterfaceDefaultMethod d = new Demo5InterfaceDefaultMethod();
		d.show();
	}
}