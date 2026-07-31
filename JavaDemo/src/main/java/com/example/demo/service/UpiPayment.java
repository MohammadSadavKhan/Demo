package com.example.demo.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service //("upiPayment")
@Primary
public class UpiPayment implements PaymentService {

    @Override
    public void pay() {
    	 System.out.println("Payment using UPI");
    }
}