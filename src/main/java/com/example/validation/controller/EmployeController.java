package com.example.validation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.validation.entity.Employe;
import com.example.validation.sevice.EmployeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employes")
public class EmployeController {
	
	@Autowired
	EmployeService employeService;
	
	
	@PostMapping
	public String insertData(@Valid @RequestBody Employe employe) {
		return employeService.insert(employe);
		
	}
	
	@GetMapping("/{id}")
	public Employe findById(@PathVariable int id) {
		return employeService.findById(id);
	}
    

}
