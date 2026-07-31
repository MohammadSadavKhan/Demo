package com.example.customer.controller;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.customer.dto.CustomerPatchRequest;
import com.example.customer.dto.CustomerRequest;
import com.example.customer.dto.CustomerResponse;
import com.example.customer.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    
    @PostMapping(value = "/registerCustomer")
    public ResponseEntity<CustomerResponse> registerCustomer(
            @Valid @RequestBody CustomerRequest request) {

        CustomerResponse response = customerService.registerCustomer(request);

        return new ResponseEntity<CustomerResponse>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/updateCustomer/{customerId}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long customerId,
    		@Valid @RequestBody CustomerRequest request) {

        CustomerResponse response = customerService.updateCustomer(customerId, request);

        return new ResponseEntity<CustomerResponse>(response, HttpStatus.CREATED);
    }

    @PatchMapping("/partiallyUpdateCustomer/{customerId}")
    public ResponseEntity<CustomerResponse> partiallyUpdateCustomer(@PathVariable Long customerId,
    		@RequestBody CustomerPatchRequest request) {
    	
    	CustomerResponse response = customerService.partiallyUpdateCustomer(customerId, request);
    	
    	return new ResponseEntity<CustomerResponse>(response, HttpStatus.CREATED);
    }
}