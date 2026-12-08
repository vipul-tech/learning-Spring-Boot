package com.viptechhub.learningspringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.DataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.viptechhub.learningspringboot.dto.StudentRequestDTO;
import com.viptechhub.learningspringboot.dto.StudentResponseDTO;
import com.viptechhub.learningspringboot.editor.FirstNamePropertyEditor;
import com.viptechhub.learningspringboot.service.StudentService;

@Controller
public class SampleController {
	
	@Autowired
	StudentService service;
	
	@ResponseBody
	@RequestMapping(path = "/save/student", method = RequestMethod.POST, consumes = "application/xml", produces = "application/json")

	//	------for producing or consuming outgoing response or incoming request in xml format, 
//	we have to add "jackson-dataformat-xml" dependency in pom.xml------
	
	private StudentResponseDTO insertStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
		return service.saveStudent(studentRequestDTO);
	}
	
	@ResponseBody
	@RequestMapping(value = "/student", method = RequestMethod.GET)
	private StudentResponseDTO getStudentByName(@RequestParam("username") String name) {
		return service.getStudentByName(name);
	}
	
	@InitBinder
	protected void initBinder(DataBinder binder) {

	    binder.registerCustomEditor(
	        String.class,
	        "firstName",
	        new FirstNamePropertyEditor()
	    );
	}
	
	@ResponseBody
	@GetMapping(path = "/fetchUser")
	public String getUserDetails(
	    @RequestParam(name = "firstName") String firstName,
	    @RequestParam(name = "lastName", required = false) String lastName,
	    @RequestParam(name = "age") int age) {

	    return "fetching and returning user details based on first name = "
	        + firstName + ", lastName = " + lastName
	        + " and age is = " + age;
	}
	
	@GetMapping("/fetchStudent")
	@ResponseBody
    public ResponseEntity<String> getStudentDetails(@RequestParam(value = "firstName") String firstName) {

        String output = "fetched User details of " + firstName;

        return ResponseEntity.status(HttpStatus.OK).body(output);
    }

}
