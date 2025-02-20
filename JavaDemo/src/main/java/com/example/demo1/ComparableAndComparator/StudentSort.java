package com.example.demo1.ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class StudentSort {

	public static void main(String[] args) {
		
	/*	Comparator<Student> com = new Comparator<Student>() {
		
			public int compare(Student s1, Student s2) {
				if(s1.getAge() > s2.getAge())
					return 1;
				else
					return -1;
			}
		}; */
		
  /*	Comparator<Student> com = new Comparator<Student>() {
			
			public int compare(Student s1, Student s2) {
				return s1.getAge() > s2.getAge() ? 1:-1;
			}
		}; */
		
//		Comparator<Student> com = (s1, s2) -> s1.getAge() > s2.getAge() ? 1:-1;

/*		Comparator<Student> com = new Comparator<Student>() {
			
			public int compare(Student s1, Student s2) {
				if(s1.getAge() > s2.getAge()) 
					return 1;
				else if (s1.getAge() == s2.getAge()) 
					return s1.getName().compareTo(s2.getName());
				else
					return -1;
			}
		}; */
		
/*		Comparator<Student> com = new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return s1.getAge() > s2.getAge() ? 1 : s1.getAge() == s2.getAge() ? s1.getName().compareTo(s2.getName()) : -1;
			}
		}; */
		
		Comparator<Student> com = (s1, s2) -> 
			s1.getAge() > s2.getAge() ? 1 : s1.getAge() == s2.getAge() ? s1.getName().compareTo(s2.getName()) : -1;
		
		List<Student> students = new ArrayList<>();
		
		students.add(new Student(32, "Sadav"));
		students.add(new Student(21, "Aman"));
		students.add(new Student(45, "Joy"));
		students.add(new Student(21, "Rahul"));
		
	//	students.forEach(s -> System.out.println(s));
		
		Collections.sort(students, com);
		
		students.forEach(s -> System.out.println(s));
	}
}