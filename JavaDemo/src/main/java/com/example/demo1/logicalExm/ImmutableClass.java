package com.example.demo1.logicalExm;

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
		set.add(new Demo(101, "Shivam"));
		
		System.out.println("Size:"+set.size());
	}
}
