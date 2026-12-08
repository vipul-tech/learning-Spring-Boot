package com.viptechhub.learningspringboot.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.viptechhub.learningspringboot.dto.StudentRequestDTO;
import com.viptechhub.learningspringboot.dto.StudentResponseDTO;
import com.viptechhub.learningspringboot.entity.Student;
import com.viptechhub.learningspringboot.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository repository;
	
	public StudentResponseDTO getStudent(int id) {
		Student student = repository.getReferenceById((long) id);
		
		StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
		
		studentResponseDTO.setId(student.getId());
		studentResponseDTO.setName(student.getName());
		studentResponseDTO.setEmail(student.getEmail());
		
		return studentResponseDTO;
	}
	
	public List<StudentResponseDTO> getAllStudents(){
		List<Student> studentList = repository.findAll();
		List<StudentResponseDTO> studentResponseDTOList = new ArrayList<>();
		for(Student student : studentList) {
			StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
			
			studentResponseDTO.setId(student.getId());
			studentResponseDTO.setName(student.getName());
			studentResponseDTO.setEmail(student.getEmail());
			
			studentResponseDTOList.add(studentResponseDTO);
		}
		return studentResponseDTOList;
	}
	
	public StudentResponseDTO saveStudent(StudentRequestDTO studentRequestDTO) {
		//convert Request DTO to Entity
		
		Student student = new Student();
		
		student.setName(studentRequestDTO.getName());
		student.setEmail(studentRequestDTO.getEmail());
		student.setPassword(studentRequestDTO.getPassword());
		
		Student savedStudent = repository.save(student);
		
		//convert Entity to Response DTO
		
		StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
		
		studentResponseDTO.setId(savedStudent.getId());
		studentResponseDTO.setName(savedStudent.getName());
		studentResponseDTO.setEmail(savedStudent.getEmail());
		
		return studentResponseDTO;
		
	}

	public StudentResponseDTO getStudentByName(String name) {
		Student student = repository.getByName(name);

		StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
		
		studentResponseDTO.setId(student.getId());
		studentResponseDTO.setName(student.getName());
		studentResponseDTO.setEmail(student.getEmail());
		
		return studentResponseDTO;
	}

}
