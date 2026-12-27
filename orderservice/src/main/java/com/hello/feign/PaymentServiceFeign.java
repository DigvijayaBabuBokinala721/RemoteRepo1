package com.hello.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PaymentService")
public interface PaymentServiceFeign {

	@GetMapping("/pay/status/{pidd}")
	String pay(@PathVariable int pidd);
//1
//2
//3
//4
//5
//6
//7
//8
//9
//10
//11
//12
//13
//14
//15
//16
//17
//18
//19
//t1
//20
//21//f33
//22
//23
//24
//25
//26
//27
//28
// 29
} 
//m
//f3
//f33
//f33
//