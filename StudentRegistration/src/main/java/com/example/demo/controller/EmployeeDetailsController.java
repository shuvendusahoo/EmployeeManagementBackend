package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.EmployeeDetails;
import com.example.demo.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/userManagement")
public class EmployeeDetailsController {

	@Autowired
	EmployeeService employeeService;

	@PostMapping("/registerEmployee")
	public ResponseEntity<Map<String, String>> registerEmployee(@RequestBody EmployeeDetails employeeDetails) {

		employeeService.saveEmployeeDetails(employeeDetails);

		Map<String, String> response = new HashMap<>();
		response.put("message", "Employee Details Saved Successfully");

		return ResponseEntity.ok(response);
	}

	@GetMapping("getEmployee/{id}")
	public Optional<EmployeeDetails> getEmployeeById(@PathVariable Long id) {
		return employeeService.getEmployeeById(id);
	}

	@GetMapping("getAllEmployeeDetails")
	public List<EmployeeDetails> getAllUsers() {
		return employeeService.getAllEmployeeDetails();
	}

	@PutMapping("/updateEmployee/{id}")
	public ResponseEntity<Map<String, String>> updateEmployee(
	        @PathVariable Long id,
	        @RequestBody EmployeeDetails employee) {

	    String msg = employeeService.updateEmployeeDetails(id, employee);

	    Map<String, String> response = new HashMap<>();
	    response.put("message", msg);

	    return ResponseEntity.ok(response);
	}


	@DeleteMapping("/deleteEmployee/{id}")
	public ResponseEntity<Map<String, String>> deleteEmployee(@PathVariable Long id) {

		employeeService.deleteEmployeeDetails(id);

		Map<String, String> response = new HashMap<>();
		response.put("message", "Employee Deleted Successfully");

		return ResponseEntity.ok(response);
	}

}