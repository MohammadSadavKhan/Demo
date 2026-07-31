package com.example.demo1.thread;

public class PrintEvenOddNum {

	static int num;
	
	public void printOddNum() {
		
		for(int i=1; i<num; i++) {
			if(i % 2 != 0) {
				System.out.println("Odd num :" +Thread.currentThread().getName() +" : "+i);
			}
		}
		
		synchronized (this) {
			
			try {
				wait(100);
			}
			catch (InterruptedException e) {
					e.printStackTrace();
			}
			notify();
		}
	}

	public void printEvenNum() {
		
		for(int i=1; i<num; i++) {
			if(i % 2 == 0) {
				System.out.println("Even num :" +Thread.currentThread().getName() +" : "+i);
			}
		}
		
		synchronized (this) {
			
			try {
				wait(100);
			}
			catch (InterruptedException e) {
				e.printStackTrace();
			}
			notify();
		}
	}
	
	public static void main(String[] args) {
		
		num = 20;
		
		PrintEvenOddNum p = new PrintEvenOddNum();
		
		Thread t1 = new Thread(new Runnable() {
			
			@Override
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
