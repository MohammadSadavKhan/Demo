package com.example.demo1.thread.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Demo3 {

	public static void main(String[] args) {

		long startTime = System.currentTimeMillis();

/*		
		ExecutorService executor = Executors.newFixedThreadPool(9); 
	
		for(int i=1; i<10; i++) {
			
			int finalI = i;
			
			executor.submit(() -> {
				
				long result = factorial(finalI);
				System.out.println(result);
			});
		}
		
		executor.shutdown();	*/
		
		ExecutorService executor = Executors.newFixedThreadPool(9); 
		
		for(int i=1; i<10; i++) {
			
			int finalI = i;
			
			executor.submit(() -> {
				
				long result = factorial(finalI);
				System.out.println(result);
			});
		}
		
		executor.shutdown();
		try {
//			executor.awaitTermination(100, TimeUnit.SECONDS);
			
			while (!executor.awaitTermination(1, TimeUnit.MILLISECONDS)) {
				System.out.println("Waiting !!!!!");
			}
			
		} catch (InterruptedException e) {
			e.printStackTrace();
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