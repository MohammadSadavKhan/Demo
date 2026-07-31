package com.example.demo1.java8.stream.map;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Demo2 {

	public static void main(String[] args) {
		
		List<User> users = new ArrayList<User>();
		
		users.add(new User(32, "Shubham", "shubham@gmail.com", "12345")); users.add(new User(3, "Rahul", "rahul@gmail.com", "admin"));
		users.add(new User(1, "MSK", "msk@gmail.com", "admin"));
		
		List<UserDTO> dtos = users.stream().map(new Function<User, UserDTO>() {
			public UserDTO apply(User user) {
				return new UserDTO(user.getId(), user.getName(), user.getEmail());
			}
		}).collect(Collectors.toList());
		
		for(UserDTO dto : dtos) {
			System.out.println(dto);
		}
	}
}