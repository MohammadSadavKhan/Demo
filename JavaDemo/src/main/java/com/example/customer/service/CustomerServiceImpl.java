package com.example.customer.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.customer.dto.CustomerPatchRequest;
import com.example.customer.dto.CustomerRequest;
import com.example.customer.dto.CustomerResponse;
import com.example.customer.entity.Customer;
import com.example.customer.exception.DuplicateEmailException;
import com.example.customer.exception.DuplicateMobileException;
import com.example.customer.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

	@Override
	public CustomerResponse registerCustomer(CustomerRequest request) {
/*
		if (customerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
		
		if (request.getMobile() != null &&
            customerRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile already exists");
        }	*/
		
		if (customerRepository.existsByEmail(request.getEmail())) {
	        throw new DuplicateEmailException("Customer already exists with email : " + request.getEmail());
	    }

	    if (customerRepository.existsByMobile(request.getMobile())) {
	        throw new DuplicateMobileException("Customer already exists with mobile : " + request.getMobile());
	    }
		
		Customer customer = new Customer();
	    customer.setName(request.getName());
	    customer.setEmail(request.getEmail());
	    customer.setMobile(request.getMobile());

	    Customer savedCustomer = customerRepository.save(customer);
		
	    return new CustomerResponse(savedCustomer.getCustomerId(), "SUCCESS");
	}
	
	@Override
	public CustomerResponse updateCustomer(Long customerId, CustomerRequest request) {
		
		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new IllegalArgumentException("Customer not found"));
		
		customer.setName(request.getName());
	    customer.setEmail(request.getEmail());
	    customer.setMobile(request.getMobile());
	    
	    customerRepository.save(customer);

	    return new CustomerResponse(customer.getCustomerId(), "Successfully updated !!!");
	}
/*	
	@Override
	public CustomerResponse partiallyUpdateCustomer(Long customerId, CustomerRequest request) {
		
		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new IllegalArgumentException("Customer not found"));
		
		if(request.getName() != null && request.getName().length() > 0)
			customer.setName(request.getName());
		
		if(request.getEmail() != null && request.getEmail().length() > 0)
			customer.setEmail(request.getEmail());
		
		if(request.getMobile() != null && request.getMobile().length() > 0)
			customer.setMobile(request.getMobile());
	    
	    customerRepository.save(customer);

	    return new CustomerResponse(customer.getCustomerId(), "Successfully partially updated !!!");
	}	*/
	
	@Override
	public CustomerResponse partiallyUpdateCustomer(Long customerId, CustomerPatchRequest request) {
	
		Customer customer = getCustomer(customerId);

	    updateName(request, customer);

	    updateEmail(request, customer, customerId);

	    updateMobile(request, customer, customerId);

	    customerRepository.save(customer);

	    return new CustomerResponse(customer.getCustomerId(), "Successfully partially updated !!!");
	}
	
	private Customer getCustomer(Long customerId) {
		
	    return customerRepository.findById(customerId)
	            .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
	}
	
	private void updateName(CustomerPatchRequest request, Customer customer) {

	    if (request.getName() == null) {
	        return;
	    }

	    String name = request.getName().trim();

	    if (name.isEmpty()) {
	        throw new IllegalArgumentException(
	                "Name cannot be empty");
	    }

	    customer.setName(name);
	}
	
	private void updateEmail(CustomerPatchRequest request, Customer customer, Long customerId) {

	    if (request.getEmail() == null) {
	        return;
	    }

	    String email = request.getEmail().trim();
	    
	    if (email.isEmpty()) {
	        throw new IllegalArgumentException(
	                "Email cannot be empty");
	    }

	    validateEmail(email, customerId);

	    customer.setEmail(email);
	}
	
	private void validateEmail(String email, Long customerId) {

		if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new IllegalArgumentException("Invalid email format");
        }

	    Optional<Customer> existingCustomer = customerRepository.findByEmail(email);

	    if (existingCustomer.isPresent()
	            && !existingCustomer.get().getCustomerId().equals(customerId)) {

	    	throw new DuplicateEmailException("Customer already exists with email : " + email);
	    }
	}
	
	private void updateMobile(CustomerPatchRequest request, Customer customer, Long customerId) {
		
		if (request.getMobile() == null) {
	        return;
	    }
		
		String mobile = request.getMobile().trim();

	    validateMobile(mobile, customerId);

	    customer.setMobile(mobile);
	}
	
	private void validateMobile(String mobile, Long customerId) {
		
		Optional<Customer> existingCustomer = customerRepository.findByMobile(mobile);

	    if (existingCustomer.isPresent()
	            && !existingCustomer.get().getCustomerId().equals(customerId)) {

	    	throw new DuplicateEmailException("Customer already exists with mobile : " + mobile);
	    }
	}
}