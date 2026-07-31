package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

//Convert List into Map based on given parameter like id, name, location etc.
public class Test101 {

	public static void main(String[] args) {

		List<Student> students = new ArrayList<Student>();
		
		students.add(new Student(23, "Mukesh", "Bangalore"));
		students.add(new Student(1, "Shubham", "Pune"));
		students.add(new Student(24, "Dhirendra", "Indore"));
		students.add(new Student(5, "Sadav", "Bangalore"));
		students.add(new Student(6, "Amit", "Pune"));
		students.add(new Student(7, "Sareen", "Hyderabad"));
		students.add(new Student(4, "Shivam", "Bangalore"));
		
		System.out.println("Students:" + students);
		
		//convert list into map based on id
		Map<Integer, Student> map1 = new HashMap<Integer, Student>();
		
		for(Student s : students) {
			map1.put(s.getId(), s);
		}
		
		map1.forEach((e,v) -> System.out.println(e +" : "+v));
		System.out.println("===========================================================");
		
		//convert list into map based on group by location
		
		Map<String, List<Student>> m2 = new HashMap<String, List<Student>>();
		
		for(int i=0; i<students.size(); i++) {
			
			if(m2.containsKey(students.get(i).getLocation())) {
				
				m2.put(students.get(i).getLocation(), 
						m2.get(students.get(i).getLocation())).add(students.get(i));
			}
			else {
				m2.put(students.get(i).getLocation(), new ArrayList<Student>());
				m2.get(students.get(i).getLocation()).add(students.get(i));
			}
		}
		
		for(Entry<String, List<Student>> e : m2.entrySet()) {
			System.out.println(e.getKey() +" : "+e.getValue());
		}
		System.out.println("===========================================================");
		
		//convert list into map by using stream API
		
		Map<String, List<Student>> m3 = students.stream().
				collect(Collectors.groupingBy(Student :: getLocation, Collectors.toList()));
		
		System.out.println(m3);
		System.out.println("===========================================================");
		
		Map<Integer, Student> m4 = students.stream().
				collect(Collectors.toMap(Student :: getId, Function.identity()));
		
		System.out.println(m4);
	}
}