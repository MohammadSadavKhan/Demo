package com.example.customer.service;

import com.example.customer.dto.CustomerPatchRequest;
import com.example.customer.dto.CustomerRequest;
import com.example.customer.dto.CustomerResponse;

public interface CustomerService {

	public CustomerResponse registerCustomer(CustomerRequest request);
	
	public CustomerResponse updateCustomer( Long customerId, CustomerRequest request);
	
	public CustomerResponse partiallyUpdateCustomer( Long customerId, CustomerPatchRequest request);
}