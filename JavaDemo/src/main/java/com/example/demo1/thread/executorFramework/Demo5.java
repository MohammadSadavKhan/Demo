package com.example.demo1.thread.executorFramework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Demo5 {

	public static void main(String[] args) {

		ExecutorService executorService = Executors.newSingleThreadExecutor();
		Future<Integer> future = executorService.submit(() -> {
			
			Thread.sleep(2000);
			
			return 42;
		});
		Integer i =null;
		try {
			i= future.get(1, TimeUnit.SECONDS);
			System.out.println(future.isDone());
			System.out.println(i);
		} catch (TimeoutException | InterruptedException | ExecutionException e) {
			System.out.println("Exception occurred :"+e);
		}
		executorService.shutdown();
	}
}