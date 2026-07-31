package com.example.demo1.singleton;

public class Demo1 {

	public static void main(String[] args) {
		
//		List<Student> list = new ArrayList<Student>();
		
		Student s1 = Student.getInstance();
		s1.setId(1);
		
		System.out.println(s1);

		Student s2 = Student.getInstance();
		s2.setId(2);
		
		System.out.println(s2);
		
//		Student s3 = Student.getInstance1(2,"Sadav",100000);
		
//		System.out.println(s3.getId());
	}
}