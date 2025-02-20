package com.example.demo1.thread;

public class PrintEvenOddNum {

	static int num;
	
	public void printOddNum() {
		
		synchronized (this) {
			
			for(int i=0; i<=num; i++) {
				if(i % 2 != 0) {
					System.out.println("Old Number:" + Thread.currentThread().getName()+" : "+i);
				}
			}
			
			try {
				wait(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			notify();
		}
	}

	public void printEvenNum() {
		
		synchronized (this) {
			
			for(int i=0; i<=num; i++) {
				if(i % 2 == 0) {
					System.out.println("Even Number:" + Thread.currentThread().getName()+" : "+i);
				}
			}
			
			try {
				wait(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			notify();
		}
	}
	
	public static void main(String[] args) {
		
		num = 20;
		
		PrintEvenOddNum p = new PrintEvenOddNum();
		
		Thread t1 = new Thread(new Runnable() {
			
			public void run() {
				p.printOddNum();
			}
		}); 
		
		Thread t2 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				p.printEvenNum();
			}
		});
		
		t1.start();
		t2.start();	
	}
}