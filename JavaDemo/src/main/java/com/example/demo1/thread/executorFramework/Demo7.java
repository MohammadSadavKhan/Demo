package com.example.demo1.thread.executorFramework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Demo7 {

	public static void main(String[] args) {

		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
	/*	
		scheduler.schedule(
				() -> System.out.println("Task execute after 5 second delay")
					, 5, TimeUnit.SECONDS);
		scheduler.shutdown();	*/
		
		scheduler.scheduleAtFixedRate(() -> System.out.println("Task execute after every 5 second."), 
				5, 2, TimeUnit.SECONDS);

		scheduler.scheduleWithFixedDelay(() -> System.out.println("Task execute with scheduleWithFixedDelay."), 
				5, 2, TimeUnit.SECONDS);
		
		scheduler.schedule(() -> { 
			System.out.println("Initiating shutdown !!!!");
				scheduler.shutdown();
		},20, TimeUnit.SECONDS);
	}
}