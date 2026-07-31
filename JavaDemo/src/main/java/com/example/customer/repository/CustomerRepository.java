package com.example.customer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.customer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	 boolean existsByEmail(String email);
	 
	 boolean existsByMobile(String mobile);
	 
	 Optional<Customer> findByEmail(String email);

	 Optional<Customer> findByMobile(String mobile);
}