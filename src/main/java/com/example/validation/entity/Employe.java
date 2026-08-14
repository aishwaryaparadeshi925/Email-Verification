package com.example.validation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Entity
@Data
public class Employe {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
	
	@NotBlank(message="Field is mandatory")
	@Size(min=2,max=5,message="Enter proper name")
private String name;
	
	@Email(message="Enter proper email format")
	@NotBlank(message="email is requried")
private String email;

	@NotBlank(message="password cannot be empty")
	@Size(min=3,max=6,message="Enter proper password")
private String password;
/**
 * @return the id
 */
public int getId() {
	return id;
}
/**
 * @param id the id to set
 */
public void setId(int id) {
	this.id = id;
}
/**
 * @return the name
 */
public String getName() {
	return name;
}
/**
 * @param name the name to set
 */
public void setName(String name) {
	this.name = name;
}
/**
 * @return the email
 */
public String getEmail() {
	return email;
}
/**
 * @param email the email to set
 */
public void setEmail(String email) {
	this.email = email;
}
/**
 * @return the password
 */
public String getPassword() {
	return password;
}
/**
 * @param password the password to set
 */
public void setPassword(String password) {
	this.password = password;
}
@Override
public String toString() {
	return "Employe [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + "]";
}


}
