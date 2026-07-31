package com.example.demo1.abstractFolderAndInterface;

abstract class Test {

	abstract void printInfo();
	
	/*
	 * There can be a final method in abstract There can be a final method in
	 * abstract class but any abstract method in class(abstract class) can not be
	 * declared as final or in simpler terms final method can not be abstract itself
	 * as it will yield an error: “Illegal combination of modifiers: abstract and
	 * final".
	 */
	final void demo1() {
    	System.out.println("Demo 1 form Test class");
    }
	
//	abstract final void demo2();
	
	void display() {
    	System.out.println("Display form Test class");
    }
}

abstract class Employee extends Test {
	
	void display( ) {
    	System.out.println("Display form Employee class");
    }
}

class Student extends Employee {
	
	void printInfo() {
		
		String name = "Ankur";
		int age = 21;
		int salary = 87890;
		
		System.out.println("Name : "+name +" , Age :"+age +" , Salary : "+ salary);
	}
	
	void display( ) {
    	System.out.println("Display form Student class");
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

//		An instance of an abstract class can not be created.
//		Test t2 = new Employee();

		Test t2 = new Student();
		t2.printInfo();
		t2.display();
		System.out.println("================================================");
		
		Student s = new Student();
		s.printInfo();
		s.display();
		System.out.println("================================================");
	}
}