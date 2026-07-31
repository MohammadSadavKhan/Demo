package com.example.demo1.ComparableAndComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//sorting with Comparator
public class StudentSort {

	public static void main(String[] args) {
		
/*		Comparator<Student> c1 = new Comparator<Student>() {
			
			public int compare(Student s1, Student s2) {
				if(s1.getAge() > s2.getAge())
					return 1;
				else
					return -1;
			}
		}; */
		
/*		Comparator<Student> c1 = new Comparator<Student>() {
			public int compare(Student s1, Student s2) {
				return s1.getAge() > s2.getAge() ? 1:-1;
			}
		}; */
		
//		Comparator<Student> c1 = (s1,s2) -> s1.getAge() > s2.getAge() ? 1:-1;
		
//sort by age and name
		
/*		Comparator<Student> c1 = new Comparator<Student>() {
			
			public int compare(Student s1, Student s2) {
				
				if(s1.getAge() > s2.getAge())
					return 1;
				else if(s1.getName() == s2.getName())
					return s1.getName().compareTo(s2.getName());
				else
					return -1;
			}
		};*/
		
/*		Comparator<Student> c1 = new Comparator<Student>() {
			
			public int compare(Student s1, Student s2) {
				
				return s1.getAge() > s2.getAge() ? 1 : s1.getAge() == s2.getAge() ?
						s1.getName().compareTo(s2.getName()) : -1;
			}
		}; */
		
		Comparator<Student> c1 = (s1, s2) -> s1.getAge() > s2.getAge() ? 1 :
			s1.getAge() == s2.getAge() ? s1.getName().compareTo(s2.getName()) : -1;
		
		List<Student> students = new ArrayList<Student>();
		
		students.add(new Student(32, "Sadav"));
		students.add(new Student(21, "Aman"));
		students.add(new Student(45, "Joy"));
		students.add(new Student(22, "Rahul"));
		students.add(new Student(45, "Boby"));
		
		students.forEach(s -> System.out.println(s));
		System.out.println("=========Sort by age==============");
		Collections.sort(students, c1);
		students.forEach(s -> System.out.println(s));
	}
}