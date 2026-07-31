package com.example.demo1.ZLogicalProgram;

import java.util.stream.Collectors;

//Count Vowels and consonants in String
public class Test116 {

	public static void main(String[] args) {
		
		String str = "hello world";
		
		long vowels = str.chars().mapToObj(c -> (char)c).filter(c -> !c.equals(' ')).
						filter(c -> "aeiou".contains(String.valueOf(c))).count();
		
		System.out.println(vowels);
		
		str.chars().mapToObj(c -> (char)c).filter(c -> !c.equals(' ')).
			filter(c -> "aeiou".contains(String.valueOf(c))).forEach(c -> System.out.println(c));
System.out.println("----------");		
		long consonants = str.chars().mapToObj(c -> (char)c).filter(c -> !c.equals(' ')).
				filter(c -> !"aeiou".contains(String.valueOf(c))).count();
		
		System.out.println(consonants);
		
		str.chars().mapToObj(c -> (char)c).filter(c -> !c.equals(' ')).
				filter(c -> !"aeiou".contains(String.valueOf(c))).forEach(c -> System.out.println(c));
System.out.println("----------");

		String result = str.chars().mapToObj(c -> (char)c).filter(c -> !c.equals(' '))
				.distinct().filter(c -> "aeiou".contains(String.valueOf(c)))
					.map(c -> String.valueOf(c)).collect(Collectors.joining());
		
		System.out.println(result);
System.out.println("----------");

//How many times vowel cames
			str.chars().mapToObj(c -> (char)c).filter(c -> !c.equals(' '))
				.filter(c -> "aeiou".contains(String.valueOf(c)))
					.map(c -> String.valueOf(c)).collect(Collectors.toList())
						.stream().collect(Collectors.groupingBy(e ->e, Collectors.counting()))
							.entrySet().stream()
								.forEach(e -> System.out.println(e.getKey() +" : "+e.getValue()));
System.out.println("----------");			
			str.toLowerCase().chars()
			   .mapToObj(c -> (char) c)
			   .filter(c -> "aeiou".indexOf(c) != -1)
			   .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
			   .forEach((k, v) -> System.out.println(k + " : " + v));
	}
}
