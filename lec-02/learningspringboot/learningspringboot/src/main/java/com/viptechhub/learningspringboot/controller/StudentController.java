package com.viptechhub.learningspringboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.learningspringboot.dto.StudentRequestDTO;
import com.viptechhub.learningspringboot.dto.StudentResponseDTO;
import com.viptechhub.learningspringboot.service.StudentService;

@RestController
@RequestMapping("/api")
public class StudentController {
	
	@Autowired
	StudentService service;
		
	@GetMapping("/student/{id}")
	private StudentResponseDTO getStudentById(@PathVariable int id) {
		return service.getStudent(id);
	}
	
	@GetMapping("/students")
	private List<StudentResponseDTO> getAllStudents(){
		return service.getAllStudents();
	}
	
	@PostMapping("/student")
	private StudentResponseDTO insertStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
		return service.saveStudent(studentRequestDTO);
	}
	
}
