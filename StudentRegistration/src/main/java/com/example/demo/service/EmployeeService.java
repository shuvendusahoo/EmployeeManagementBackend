package com.example.demo.service;

import com.example.demo.Entity.EmployeeDetails;
import java.util.List;
import java.util.Optional;
public interface EmployeeService {

	public String saveEmployeeDetails(EmployeeDetails employeeDetails);

	public Optional<EmployeeDetails> getEmployeeById(Long id);

	public List<EmployeeDetails> getAllEmployeeDetails();

	public String updateEmployeeDetails(Long id, EmployeeDetails employeeDetails);

	public void deleteEmployeeDetails(Long id);
}
