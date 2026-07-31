package com.example.demo1.thread;

public class Demo1 extends Thread {

	public void run() {
		System.out.println("Call run method");
	}
	
	public static void main(String[] args) {
		 
		Demo1 d = new Demo1();
		d.start();
	}
}