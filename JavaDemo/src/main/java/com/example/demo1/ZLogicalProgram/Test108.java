package com.example.demo1.ZLogicalProgram;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Count duplicate from multiple list
public class Test108 {

	public static void main(String[] args) {
		
		List<Integer> list1 = Arrays.asList(1,2,3,3,4,5,6,6);
		
		List<Integer> list2 = Arrays.asList(1,1,4,8);
		
		List<Integer> list3 = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList());
		
//		System.out.println(list3.size() +" : "+list3);
		
		Map<Integer, Long> map = list3.stream().collect(Collectors.groupingBy(e -> e, Collectors.counting()));
		
//		System.out.println(map);
		
		map.entrySet().stream().filter(e -> e.getValue() > 1).
			forEach(e -> System.out.println(e.getKey() +" : "+e.getValue()));
		
		System.out.println("=======================");
		
		Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList()).
			stream().collect(Collectors.groupingBy(e -> e, Collectors.counting())).
				entrySet().stream().filter(e -> e.getValue() > 1).
					forEach(e -> System.out.println(e.getKey() +" : "+e.getValue()));
		
		System.out.println("=======================");

//Count duplicate from multiple list and store in a list		
		List<Integer> result = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toList())
						.stream().collect(Collectors.groupingBy(e -> e, Collectors.counting()))
					.entrySet().stream().filter(e -> e.getValue() > 1)
					.map(e -> e.getKey()).collect(Collectors.toList());
		System.out.println(result);
	}
}