package com.example.demo1.ZLogicalProgram;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class User {
	private int userId;
    private String name;
	
    public User(int userId, String name) {
		super();
		this.userId = userId;
		this.name = name;
	}
    
    @Override
    public boolean equals(Object obj) {

    	if(this == obj) return true ;
    	
    	if(!(obj instanceof User)) return false ;
    	
    	User user = (User) obj ; 
    	
    	return userId == user.userId;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }

	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}

public class EqualsAndHashCode {

	public static void main(String[] args) {
		
		Set<User> set = new HashSet<>();
		set.add(new User(101, "John"));
		set.add(new User(101, "John"));

		System.out.println(set.size());
		
		set.forEach(s -> System.out.println(s.getUserId() +" : "+s.getName()));
	}
}
