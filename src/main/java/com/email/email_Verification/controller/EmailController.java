package com.email.email_Verification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.email.email_Verification.service.EmailService;

@Controller
public class EmailController {

	@Autowired
	EmailService emailService;
	
	
	@GetMapping("/r")
	public String home() {
		return "register";
	}
	
	
	@PostMapping("/register")
	public String register(@RequestParam String name,@RequestParam String email) {
		emailService.SendEmail(email);
		return "Success";
		
	}
	
	
	@GetMapping("/verify")
	@ResponseBody
	public String verify() {
		return "Email Verified"
;	}

}
