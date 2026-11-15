package com.hello.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import feign.FeignException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(FeignException.FeignServerException.class)
	public ResponseEntity<String> handelDownStreamException(){
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("downstream down");
	}
}
