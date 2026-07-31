package com.example.demo1.thread.executorFramework;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class Demo2 {

	public static void main(String[] args) {

		Executor executor = Executors.newFixedThreadPool(9);
		
		for(int i=1; i<10; i++) {
			
			int finalI = i;
			
			executor.execute(() -> {
				
				long result = factorial(finalI);
				System.out.println(result);
			});
		}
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