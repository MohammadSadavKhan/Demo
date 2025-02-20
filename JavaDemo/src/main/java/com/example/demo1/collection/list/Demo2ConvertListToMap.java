package com.example.demo1.collection.list;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo2ConvertListToMap {

	public static void main(String[] args) {
		
		List<Employee> list = new ArrayList<Employee>();
		
		list.add(new Employee(23, "Mukesh", "Bangalore"));
		list.add(new Employee(1, "Shubham", "Pune"));
		list.add(new Employee(24, "Dhirendra", "Indore"));
		list.add(new Employee(5, "Sadav", "Bangalore"));
		list.add(new Employee(6, "Amit", "Pune"));
		list.add(new Employee(7, "Sareen", "Hyderabad"));
		list.add(new Employee(4, "Shivam", "Bangalore"));
		
		Map<String, List<Employee>> map1 = new HashMap<String, List<Employee>>();
		
		for(int i=0; i< list.size(); i++) {
			if(map1.containsKey(list.get(i).getLocation())) {
				map1.put(list.get(i).getLocation(), map1.get(list.get(i).getLocation())).add(list.get(i));
			}
			else {
				map1.put(list.get(i).getLocation(), new ArrayList<Employee>());
				map1.get(list.get(i).getLocation()).add(list.get(i));
			}
		}
		
//		System.out.println(map1);
		
		Map<String, List<Employee>> map2 = list.stream().collect(Collectors.groupingBy(Employee :: getLocation, Collectors.toList()));
		
		System.out.println(map2);
	}
}