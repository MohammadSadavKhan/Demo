package com.example.demo1.abstractFolder;

abstract class Test {
	
	abstract void printInfo();
	
	void display() {
    	System.out.println("Display from Test class");
    }
}

class Employee extends Test {
	
	void printInfo() {
		
		String name = "Ankur";
		int age = 21;
		int salary = 87890;
		
		System.out.println("Name : "+name +" , Age :"+age +" , Salary : "+salary);
	}
	
	void display( ) {
    	System.out.println("Display form Employee class");
    }
}

public class Demo1 {

	public static void main(String[] args) {
		
		Test t1 = new Test() {
			
			@Override
			void printInfo() {
				System.out.println("Test class method implementation......");
			}
		};
		
		t1.printInfo();
		t1.display();
		System.out.println("================================================");
		
		Test t2 = new Employee();
		t2.printInfo();
		t2.display();
		System.out.println("================================================");
		
		Employee e = new Employee();
		e.printInfo();
		e.display();
	}
}
