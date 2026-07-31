package com.example.demo1.java8.stream.map;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {

	public static void main(String[] args) {
		
		List<User> users = new ArrayList<User>();
		
		users.add(new User(32, "Shubham", "shubham@gmail.com", "12345")); users.add(new User(3, "Rahul", "rahul@gmail.com", "admin"));
		users.add(new User(1, "MSK", "msk@gmail.com", "admin"));
		
		List<UserDTO> userDTOs = new ArrayList<UserDTO>();
		
		for(User user : users) {
			userDTOs.add(new UserDTO(user.getId(), user.getName(), user.getEmail()));
		}
		
		for(UserDTO dto : userDTOs) {
			System.out.println(dto);
		}
	}
}