package com.example.demo1.ZLogicalProgram;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test527 {

	public static void main(String[] args) {

		String s = "maabccdbex";
		
		Map<Character, Long> map = s.chars().mapToObj(c -> (char) c).
				collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(map);

		boolean b = true;
		for(Map.Entry<Character, Long> m : map.entrySet()) {
			if(m.getValue() == 1 && b) {
				System.out.println("If : "+m);
				b = false;
			}
		}	
		
//		System.out.println(map.entrySet().stream().filter(m -> m.getValue() == 1).findFirst().get());
		
		System.out.println(s.chars().mapToObj(c -> (char) c).
			collect(Collectors.groupingBy(c -> c, Collectors.counting())).
			entrySet().stream().filter(m -> m.getValue() == 1).findFirst().get());
		
		Map<Character, Long> frequencyMap = s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
		
		System.out.println(frequencyMap.entrySet().stream().
					filter(entry -> entry.getValue() == 1).findFirst());
		
		System.out.println(s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).
                	entrySet().stream().filter(entry -> entry.getValue() == 1).findFirst().get());
    }
}