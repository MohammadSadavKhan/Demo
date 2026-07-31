package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

/*	
	@Autowired
	@Qualifier("creditCardPayment")
	private PaymentService paymentService; */
/*	
	private PaymentService paymentService;
	
	public PaymentController(@Qualifier("creditCardPayment") PaymentService paymentService) {
		this.paymentService = paymentService;
	} */
	
	private PaymentService paymentService;
	
	@Autowired
	public void setPaymentService(@Qualifier("creditCardPayment") PaymentService paymentService) {
		this.paymentService = paymentService;
	}
	
	@GetMapping("/demo")
	public void payment() {
	System.out.println("Call");	
		paymentService.pay();
	}
}
