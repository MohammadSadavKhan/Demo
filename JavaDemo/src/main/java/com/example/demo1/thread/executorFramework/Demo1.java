package com.example.demo1.thread.executorFramework;

public class Demo1 {

	public static void main(String[] args) {

/* 1		
		for(int i=1; i<10; i++) {
			System.out.println(factorial(i));
		} */

		long startTime = System.currentTimeMillis();
/* 2		
		
		for(int i=1; i<10; i++) {
			System.out.println(factorial(i));
		}
		
		 */
		
/* 3		
		for(int i=1; i<10; i++) {
			
			int finalI = i;
			
			Thread thread = new Thread(
					() -> {
						
						long result = factorial(finalI);
						System.out.println(result);
					}
					);
			thread.start();
		} */
		
		Thread[] threads = new Thread[9];
		
		for(int i=1; i<10; i++) {
			
			int finalI = i;
			
			threads[i-1] = new Thread(
					() -> {
						
						long result = factorial(finalI);
						System.out.println(result);
					}
					);
			threads[i-1].start();
		}
		
		for(Thread thread : threads) {
			try {
				thread.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		System.out.println("Total Time : " + (System.currentTimeMillis() - startTime));
	}
	
	private static long factorial(int n) {
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		long result = 1;
		
		for(int i=1; i<=n; i++) {
			result = result * i;
		}
		
		return result;
	}
}