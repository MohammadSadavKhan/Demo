package com.example.demo1.logicalExm;

import java.util.ArrayList;
import java.util.List;

public class CharCount {

	public static void main(String[] args) {
		
		String str = "Mohammad Sadav Khan";

/*		String[] arr = str.split(" ");
		
		int count = 0;
		
		for(int i=0; i<arr.length; i++) {
			count = count + arr[i].length();
		}
		System.out.println("Count : "+count); */
		
//		System.out.println("Count : "+ str.chars().filter(c -> c != ' ').count());
		
/*		String result = str.chars().mapToObj(c -> String.valueOf((char)c)).
				distinct().collect(Collectors.joining());
		
		System.out.println(result); */
		
/*		Map<Character, Long> map = str.chars().filter(c -> c != ' ').mapToObj(c -> (char) c).
				collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(map); */
		
		List<String> list = new ArrayList<String>();
		
		list.add("Mohammad");
		list.add("Sadav");
		list.add("Khan");
		
		System.out.println(list);
		
		System.out.println("Count : " + list.stream().mapToInt(s -> s.length()).sum());
	}
}