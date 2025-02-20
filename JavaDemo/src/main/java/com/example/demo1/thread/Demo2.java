package com.example.demo1.thread;

public class Demo2 implements Runnable {

	public void run() {
		System.out.println("Call run method.......");
	}
	public static void main(String[] args) {
		
		Demo2 d = new Demo2();
		
		Thread t1 = new Thread(d);
		Thread t2 = new Thread(d);
		
		t1.start();
		t2.start();
	}
}