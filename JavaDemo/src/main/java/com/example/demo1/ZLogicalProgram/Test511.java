package com.example.demo1.ZLogicalProgram;

import java.util.stream.IntStream;

//Prime Number Check : A prime number is a natural number greater than 1, divisible only by 1 and itself.
public class Test511 {

	public static void main(String[] args) {
		
		int num = 10007;
		
        boolean isPrime = true;
/*        
        for(int i = 2; i < num/2; i++) {
        	if(num % i == 0) {
        		isPrime = false;
        		break;
        	}
        } */
        
        isPrime = num > 1 && IntStream.rangeClosed(2, (int)Math.sqrt(num))
        		.noneMatch(i -> num % i == 0);
        
        if (isPrime)
            System.out.println("Given number "+ num +" is prime Number");
        else
        	System.out.println("Given number "+ num +" is not prime Number");
	}
}