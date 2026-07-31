package com.example.demo1.thread.executorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo6 {

	public static void main(String[] args) {

		ExecutorService executorService = Executors.newSingleThreadExecutor();
		Future<Integer> future = executorService.submit(() -> {
			
			Thread.sleep(2000);
			System.out.println("Hello");
			return 42;
		});
		
		try {
			Thread.sleep(1);
		} catch (InterruptedException e) {
			System.out.println("Exception occurred :"+e);
		}
		
//		future.cancel(true);
		future.cancel(false);
		System.out.println(future.isCancelled());
		System.out.println(future.isDone());
		
		executorService.shutdown();
	}
}