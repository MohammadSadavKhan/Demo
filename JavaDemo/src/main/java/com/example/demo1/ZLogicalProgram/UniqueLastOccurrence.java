package com.example.demo1.ZLogicalProgram;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Write a program in java for given input or output 
//input==> abbbccab1dcd
//output==> cab1d

public class UniqueLastOccurrence {
	
    public static void main(String[] args) {
        String input = "abbbccab1dcd";
        System.out.println("Input: " + input);

        String output = getLastUniqueCharacters(input);
        System.out.println("Output: " + output);
    }

/*    private static String getLastUniqueCharacters(String input) {
        // Use LinkedHashMap to preserve insertion order
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        // Traverse from left to right and store last index of each character
        for (int i = 0; i < input.length(); i++) {
            map.put(input.charAt(i), i);
        }

        // Sort by values (index) to get characters in order of their last appearance
        return map.entrySet().stream()
                .sorted((e1, e2) -> Integer.compare(e1.getValue(), e2.getValue()))
                .collect(StringBuilder::new,
                        (sb, e) -> sb.append(e.getKey()),
                        StringBuilder::append)
                .toString();
    }		*/

 /*   
    private static String getLastUniqueCharacters(String input) {
    	
    	StringBuilder output = new StringBuilder();

        // Step 1: Count character occurrences
    	Map<Character, Integer> charCount = new LinkedHashMap<>();
        for (char ch : input.toCharArray()) {
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Append characters that occur only once
        for (char ch : input.toCharArray()) {
            if (charCount.get(ch) == 1) {
                output.append(ch);
            }
        }
        
        return output.toString();
    }	*/
/*    
    private static String getLastUniqueCharacters(String input) {
    	
    	String output = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() >= 1)
                .map(Map.Entry::getKey)
                .map(String::valueOf)
                .collect(Collectors.joining());
        
        return output;
    }	*/
    
    private static String getLastUniqueCharacters(String input) {
    	
    	String output = IntStream.range(0, input.length())
                .boxed()
                .collect(Collectors.toMap(
                        i -> input.charAt(i),   // key: character
                        i -> i,                 // value: last index
                        (oldVal, newVal) -> newVal,  // keep last index on duplicate
                        LinkedHashMap::new     // maintain insertion order
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())  // sort by last index
                .map(entry -> entry.getKey().toString())
                .collect(Collectors.joining());

        return output;
    }
}