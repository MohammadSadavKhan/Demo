package com.example.demo1.polymorphism;

class Bank {
	public float rateOfInterest() {
		return 2.0f;
	}
}

class SBI extends Bank {
	public float rateOfInterest() {
		return 10.6f;
	}
}

class ICICI extends Bank {
	public float rateOfInterest() {
		return 6.6f;
	}
}

class HDFC extends Bank {
	public float rateOfInterest() {
		return 9.5f;
	}
}

public class Demo3Overriding {
	
	public static void main(String[] args) {

		Bank b = new Bank();
		System.out.println("Rate of interest of Default is : "+b.rateOfInterest());
		System.out.println("=====================================");
		
		b = new SBI();
		System.out.println("Rate of interest of SBI is : "+b.rateOfInterest());
		System.out.println("=====================================");
		
		b = new ICICI();
		System.out.println("Rate of interest of ICICI is : "+b.rateOfInterest());
		System.out.println("=====================================");
		
		b = new HDFC();
		System.out.println("Rate of interest of HDFC is : "+b.rateOfInterest());
		System.out.println("=====================================");
	}
}



