package com.example.validation.exception;

public class EmployeNotFoundException extends RuntimeException{

	public EmployeNotFoundException(String msg) {
		super(msg);
	}

}
