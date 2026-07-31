package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//Find second largest string.
public class Test518 {

	public static void main(String[] args) {
		
		String a = "I am a good programmer";
/*		
		String[] s = a.split(" ");
		
		List<String> list = new ArrayList<String>();
		
		for(int i=0; i<s.length; i++) {
			list.add(s[i]);
		}
		
		Comparator<String> com = (c1, c2) -> c1.length() > c2.length() ? 1 : -1;
		
		Collections.sort(list, com);
		
		System.out.println(list);
		
		if(list.size() >= 2)
			System.out.println(list.get(list.size()-2));
		else
			System.out.println("Only one string is available............");	*/
/*		
		String[] l = a.split(" ");
		
		List<String> list = Arrays.stream(l).collect(Collectors.toList());

		Comparator<String> com =(s1, s2) -> s1.length() > s2.length() ? 1 : -1;
		
		list.forEach(s -> System.out.println(s +" : "+s.length()));
		System.out.println("=======================");
		
		list.stream().sorted(Collections.reverseOrder(com)).forEach(c -> System.out.println(c +" : "+c.length()));
		System.out.println("=======================");
		
		Optional<String> s = list.stream().sorted(Collections.reverseOrder(com)).limit(2).skip(1).findFirst(); 
		
		if(s.isPresent())
			System.out.println("Second largest string is :" +s.get()+" : "+s.get().length());
		else
			System.out.println("Only one string is available............");		*/
/*		
		Optional<String> s = Arrays.stream(a.split(" " )).collect(Collectors.toList()).
			stream().sorted((s1, s2) -> s1.length() < s2.length() ? 1 : -1).
				limit(2).skip(1).findFirst(); */

		Optional<String> s = Arrays.stream(a.split(" " )).collect(Collectors.toList()).
				stream().sorted(Collections.reverseOrder((s1, s2) -> s1.length() > s2.length() ? 1 : -1)).
				limit(2).skip(1).findFirst();	
		
		if(s.isPresent())
			System.out.println("Second largest string is :" +s.get()+" : "+s.get().length());
		else
			System.out.println("Only one string is available............");  	
		
		System.out.println(Arrays.stream(a.split(" ")).collect(Collectors.toList())
			.stream().sorted(Collections.reverseOrder()).limit(2).skip(1).
				findFirst().get());
	}
}