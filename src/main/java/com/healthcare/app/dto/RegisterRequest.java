package com.healthcare.app.dto;

import com.healthcare.app.model.Role;
import lombok.Data;

import java.util.Set;


public class RegisterRequest {
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private Set<Role> roles; // client supplies role(s) for dev/demo; in prod role assignment is admin-only
    
	public RegisterRequest(String email, String password, String firstName, String lastName, Set<Role> roles) {
		super();
		this.email = email;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.roles = roles;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public Set<Role> getRoles() {
		return roles;
	}
	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}
    
    
}
