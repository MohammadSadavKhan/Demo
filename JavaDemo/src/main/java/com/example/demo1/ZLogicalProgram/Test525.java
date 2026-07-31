package com.example.demo1.ZLogicalProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

///Return all unique triplets in the array that sum to 0.
//nums = [-2, 0, 1, 1, 2]
public class Test525 {
	
	public static void main(String[] args) {
		
		List<Integer> l = new Random().ints(20, 2, 120).boxed().sorted().collect(Collectors.toList());
		System.out.println("Size : "+ l.size() +" , list : "+ l);
		
//		int[] nums = {-1, 0, 1, 2, -1, -4};
		int[] nums = {-2, 0, 1, 1, 2, 4, 5, -9, 3, 9, -12};
      System.out.println(threeSum(nums));
		
      Set<List<Integer>> triplets = IntStream.range(0, nums.length).boxed().
    		  							flatMap(i -> IntStream.range(i+1, nums.length).boxed().
    		  									flatMap(j -> IntStream.range(j+1, nums.length).
    		  											mapToObj(k -> Arrays.asList(nums[i], nums[j], nums[k]))
    		  									)
    		  							).
    		  							filter(list -> list.stream().mapToInt(Integer :: intValue).sum() == 0).
    		  						collect(Collectors.toSet());
		
		triplets.forEach(System.out::println);		
	}

	public static List<List<Integer>> threeSum(int[] nums) {
		
		List<List<Integer>> result = new ArrayList<>();
		
		Arrays.sort(nums);
		
		for (int i = 0; i < nums.length - 2; i++) {
			
			// Skip duplicates for the first number
			if (i > 0 && nums[i] == nums[i - 1]) continue;
			
			int left = i + 1;         // Second pointer
			int right = nums.length - 1; // Third pointer
			
			while (left < right) {
				
				int sum = nums[i] + nums[left] + nums[right];
				
				if (sum == 0) {
				
					result.add(Arrays.asList(nums[i], nums[left], nums[right]));
					
					// Skip duplicates for left and right
					while (left < right && nums[left] == nums[left + 1]) left++;
					while (left < right && nums[right] == nums[right - 1]) right--;
					
					left++;
					right--;
					
				}
				else if (sum < 0) {
					left++;  // Need a larger number
				}
				else {
					right--; // Need a smaller number
				}
			}
		}
		
		return result;
	}
}