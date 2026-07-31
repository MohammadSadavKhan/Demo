package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Count character for given string or from parameter and find every char count.
public class Test501 {

	public static void main(String[] args) {

		String str = "Mohammad Sadav Khan";
/*
		String[] arr = str.split(" ");
		
		int count = 0;
		
		for(int i=0; i<arr.length; i++) {
			count = count + arr[i].length();
		}
		
		System.out.println("Count : "+count); 	*/
		
//		System.out.println("Count : "+str.chars().filter(c -> c != ' ').count());
		
//		System.out.println("Count : " +Arrays.stream(str.split(" ")).mapToInt(s -> s.length()).sum());

/*		
//DistinctChars		
		Set<Character> distinctChars = new LinkedHashSet<>();	
		
		for (char ch : str.toCharArray()) {
		        distinctChars.add(ch);
		}
		System.out.println(distinctChars);	*/
/*		
		String result = str.chars().mapToObj(c -> String.valueOf((char)c)).
				distinct().collect(Collectors.joining());
		
		System.out.println(result); */
/*		
		Map<Character, Long> map = str.chars().filter(c -> c != ' ').mapToObj(c -> (char) c).
				collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(map);	*/
		
		List<String> list = new ArrayList<String>();
		
		list.add("Mohammad");
		list.add("Sadav");
		list.add("Khan");
		
		System.out.println(list);
		
		System.out.println("Count : " + list.stream().mapToInt(s -> s.length()).sum());
		
		String[] s = str.split("");
		
		Map<String, Long> map = Arrays.asList(s).stream().map(v -> v.toUpperCase()).
				collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(map);
	}
}