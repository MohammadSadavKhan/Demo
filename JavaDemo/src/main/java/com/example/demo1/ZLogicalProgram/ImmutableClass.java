package com.example.demo1.ZLogicalProgram;

import java.util.HashSet;

final class Demo {

	private final int id;
	private final String name;
	
	public Demo(int id, String name) {
		super();
		this.id=id;
		this.name=name;
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
}

class ImmutableClass {
	public static void main(String[] args) {
		
		HashSet<Demo> set = new HashSet<>();
		
		set.add(new Demo(101, "Shivam"));
		set.add(new Demo(102, "Shivam"));
System.out.println(set.size());
		set.forEach(s -> System.out.println(s.getId() +" : "+s.getName()));
	}
}
