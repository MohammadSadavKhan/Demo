package com.example.demo1.thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MyCallable implements Callable<String> {

	public String call() throws Exception {
		
		return "Callable result";
	}
	
	public static void main(String[] args) throws Exception {
		
		ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<String> future = executor.submit(new MyCallable());
        System.out.println("Result: " + future.get());  // Blocking call
        executor.shutdown();
	}
}
