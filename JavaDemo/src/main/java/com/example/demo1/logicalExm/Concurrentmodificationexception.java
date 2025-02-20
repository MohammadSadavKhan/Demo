package com.example.demo1.logicalExm;

import java.util.ArrayList;

public class Concurrentmodificationexception {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();

		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);

		for(Integer i : list) {
			if(i.equals(2)) {
				list.remove(i);
			}
		}
	}
}