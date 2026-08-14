package com.example.validation.sevice; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.validation.entity.Employe;
import com.example.validation.exception.EmployeNotFoundException;
import com.example.validation.repository.EmployeRepository;

@Service 
public class EmployeService {

    @Autowired
     EmployeRepository employeRepository;

      public String insert(Employe employe) { 
      employeRepository.save(employe); 
      return "data inserted";
    }
      
     public Employe findById(int id) {
    	 return employeRepository.findById(id).orElseThrow(()->new EmployeNotFoundException("Something went wrong"));
     }
}
