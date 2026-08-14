package com.example.validation.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(exception = EmployeNotFoundException.class)
	public ResponseEntity<Map<String,Object>> empNotFoundException(EmployeNotFoundException ex) {
		Map<String,Object>map=new HashMap<String,Object>();
		map.put("timestamp",LocalDateTime.now());
		map.put("status",HttpStatus.NOT_FOUND);
		map.put("Meassage",ex.getMessage());
		
		return new ResponseEntity<Map<String,Object>>(map, HttpStatus.NOT_FOUND);
		}
	

}
