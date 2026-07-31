package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service ("creditCardPayment")
public class CreditCardPayment implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Payment using Credit Card");
    }
}