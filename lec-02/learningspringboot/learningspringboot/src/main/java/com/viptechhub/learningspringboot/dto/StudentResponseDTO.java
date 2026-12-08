package com.viptechhub.learningspringboot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StudentResponseDTO {
	
	@JsonProperty("student_id")
	int id;
	String name;
	String email;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
