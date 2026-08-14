package com.example.validation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.validation.entity.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Integer>  {

}
