package com.example.demo1.logicalExm;

public class DemoFinalize {

	public static void main(String[] args) {
		
		DemoFinalize df = new DemoFinalize();
		
		System.out.println("Hashcode is : "+df.hashCode());
		
		df = null;
		
		// calling the garbage collector using gc()
		
		System.gc();
		
//		System.out.println("End of the garbage collection." + df.hashCode());     
		
	}
	// defining the finalize method   
	protected void finalize()     
	{     
		System.out.println("Called the finalize() method");     
	}     
}
