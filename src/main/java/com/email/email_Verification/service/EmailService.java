package com.email.email_Verification.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
 
	@Autowired
	JavaMailSender javaMailSender;
	
	public void SendEmail(String email) {
	String link="http://localhost:8085/verify";
	
	SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
	simpleMailMessage.setTo(email);
	simpleMailMessage.setSubject("Email Verification");
	simpleMailMessage.setText("please clickl the link to verify your account " + link);
	
	javaMailSender.send(simpleMailMessage);
	}
	

}
