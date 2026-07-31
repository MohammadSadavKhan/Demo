package com.example.customer.dto;

public class CustomerResponse {

	private Long customerId;
	private String status;
	
	public CustomerResponse(Long customerId, String status) {
        this.customerId = customerId;
        this.status = status;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getStatus() {
        return status;
    }
}