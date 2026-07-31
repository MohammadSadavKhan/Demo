package com.example.demo1.ZLogicalProgram;

//An Armstrong number (also called a Narcissistic number) is a number that 
//is equal to the sum of its own digits each raised to the power of the number of digits.
//Example 1 : 1, 153, 370, 371, 407 (3-digit Armstrong numbers)
//Example 2 : 1634, 8208, 9474 (4-digit)
//Example 3 : 54748, 92727 (5-digit)

public class Test512 {

	public static void main(String[] args) {
		
		int num = 153, sum = 0, original = num;
		
		int totalDigits = String.valueOf(num).length();
/*
		while(num > 0) {
			 int digit = num % 10 ;
			 sum += Math.pow(digit, totalDigits); 
			 num = num /10;
		} */
		
		sum = String.valueOf(num).chars().map(c -> Character.getNumericValue(c))
				.map(d -> (int) Math.pow(d, totalDigits)).sum();
		
		if (sum == original)
            System.out.println("Given number "+original +" is an armstrong Number");
        else
        	System.out.println("Given number "+original +" is not an armstrong Number");
	}
}