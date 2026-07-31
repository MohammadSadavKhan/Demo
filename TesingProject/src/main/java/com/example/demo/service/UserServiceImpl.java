package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserRequest;
import com.example.demo.entity.Skill;
import com.example.demo.entity.User;
import com.example.demo.exception.SkillNotFound;
import com.example.demo.repo.SkillRepository;
import com.example.demo.repo.UserRepository;

@Service
public class UserServiceImpl {

	@Autowired
    private UserRepository userRepository;
	
	private SkillRepository skillRepository;
	
	public UserServiceImpl(SkillRepository skillRepository) {
		this.skillRepository = skillRepository;
	}
	
	public User createUser(UserRequest userRequest) {
		
		User user = new User();
		
		if(userRequest.getId() > 0) {
			user.setId(userRequest.getId());
		}
		
		user.setName(userRequest.getName());
		user.setEmail(userRequest.getEmail());
		user.setProfile(userRequest.getProfile());
		user.setOrders(userRequest.getOrders());
		
		List<Skill> skills = userRequest.getSkills().stream()
								.map(id -> skillRepository.findById(id)
								.orElseThrow(() -> new SkillNotFound("Skill not found: " + id, HttpStatus.BAD_REQUEST)))
								.collect(Collectors.toList());
		
		user.setSkills(skills);
		
		return userRepository.save(user);
	}
	
	public List<User> getUsers() {
		return userRepository.findAll();
	}
	
	public void deleteUser(int userId) {
		
		Optional<User> user = userRepository.findById(userId);
		
		if(user.isPresent())
			userRepository.deleteById(userId);
	}
}
