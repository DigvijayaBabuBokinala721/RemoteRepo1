package com.hello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hello.feign.PaymentServiceFeign;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	@Autowired
	private PaymentServiceFeign paymentService;
	
	@PostMapping("/product/{pid}")
	public ResponseEntity<String> orderProduct(@PathVariable int pid){
		
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(paymentService.pay(pid));
	}
}
