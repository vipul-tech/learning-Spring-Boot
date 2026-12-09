package com.viptechhub.practicespringboot_2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot_2.util.EmployeeDAO;
import com.viptechhub.practicespringboot_2.utility.EmployeeUtil;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	
	@Autowired
	EmployeeUtil employeeUtil;
	
	@Autowired
	EmployeeDAO employeeDAO;
	
	@GetMapping("/fetchEmployee")
	public String fetchEmployee() {
		System.out.println("item fetched");
		return "item fetched";
	}
	
	@GetMapping("/fetchEmployee2")
	public String fetchEmployee2() {
		System.out.println("item fetched 2");
		return "item fetched 2";
	}
	
	@GetMapping("/fetchEmployee3")
	public String fetchEmployee3() {
		employeeUtil.employeeHelperMethod();
		System.out.println("item fetched 3");
		return "item fetched 3";
	}
	
	@DeleteMapping("/deleteEmployee")
	public String deleteEmployee() {
		System.out.println("item removed");
		return "item deleted";
	}
	
	@GetMapping("/fetchEmployee4")
	public String fetchEmployee4() {
		employeeUtil.employeeHelperMethod2(12, "Vipul");
		System.out.println("item fetched 4");
		return "item fetched 4";
	}

	@GetMapping("/fetchEmployee5")
	public String fetchEmployee5() {
		employeeUtil.employeeHelperMethod3(employeeDAO);
		System.out.println("item fetched 5");
		return "item fetched 5";
	}
	
}
