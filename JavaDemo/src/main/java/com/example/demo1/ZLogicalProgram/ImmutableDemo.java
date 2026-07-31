package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.List;

public class ImmutableDemo {

	public static void main(String[] args) {

		List<Skills> skills = new ArrayList<Skills>();
		
		skills.add(new Skills(1, "java"));
		skills.add(new Skills(2, "spring boot"));
		
		ImmutableEmployeeObject employee = new ImmutableEmployeeObject("Sadav", 34, 45356, skills, "IT");
		
		System.out.println(employee);
		
		List<Skills> list = employee.getSkills();
		
		System.out.println(list);
		
		list.add(new Skills(3, "Microservices"));
		
		System.out.println(employee);

		System.out.println(list);
	}
}