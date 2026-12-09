package com.viptechhub.practicespringboot_2.utility;

import org.springframework.stereotype.Service;

import com.viptechhub.practicespringboot_2.util.EmployeeDAO;

@Service
public class EmployeeUtil {

	public void employeeHelperMethod() {
		System.out.println("employee helper method called");
	}

	public void employeeHelperMethod2(int val, String str) {
		System.out.println("employee helper method2 called with value : " + val + " & name : " + str);
	}

	public void employeeHelperMethod3(EmployeeDAO employeeDAO) {
		System.out.println("employee helper method3 called with EmployeeDAO");
	}
	
}
