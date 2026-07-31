package com.example.demo1.ZLogicalProgram;

import java.util.HashMap;
import java.util.Map;

public class Test111 {

	public static void main(String[] args) {
		
		Map<Employee, String> map = new HashMap<Employee, String>();
		
		Employee e1 = new Employee(23, "Rahul", 29, "IT", 109d);
        Employee e2 = new Employee(23, "Rahul", 29, "IT", 109d);
        
        map.put(e1, "Developer");
        map.put(e2, "Manager");

        System.out.println(map);
        System.out.println(map.size());
        System.out.println(map.get(e1));
	}
}