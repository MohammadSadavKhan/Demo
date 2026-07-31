package com.example.demo1.thread;

public class MyRunnable implements Runnable {

	public void run() {
		System.out.println("Runnable is running");
	}
	
	public static void main(String[] args) {
		
		Thread t1 = new Thread(new MyRunnable());
		Thread t2 = new Thread(new MyRunnable());
		
		t1.start();
		t2.start();
	}
}
