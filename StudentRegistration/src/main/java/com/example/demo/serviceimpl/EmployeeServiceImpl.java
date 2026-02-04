package com.example.demo.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.EducationDetail;
import com.example.demo.Entity.EmployeeDetails;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;

	@Override
	public String saveEmployeeDetails(EmployeeDetails employeeDetails) {
		if (employeeDetails.getEducationDetails() != null) {
			for (EducationDetail edu : employeeDetails.getEducationDetails()) {
				edu.setEmployeeDetails(employeeDetails);
			}
		}
		employeeRepository.save(employeeDetails);
		return "Employee Details Successfully";
	}

	@Override
	public Optional<EmployeeDetails> getEmployeeById(Long id) {
		Optional<EmployeeDetails> EmployeeDetails = employeeRepository.findById(id);
		return EmployeeDetails;
	}

	@Override
	public List<EmployeeDetails> getAllEmployeeDetails() {
		return employeeRepository.findAll();
	}

	@Override
	public String updateEmployeeDetails(Long id, EmployeeDetails updatedEmployee) {

		EmployeeDetails existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));

		// Employee fields
		existingEmployee.setFirstName(updatedEmployee.getFirstName());
		existingEmployee.setLastName(updatedEmployee.getLastName());
		existingEmployee.setEmail(updatedEmployee.getEmail());
		existingEmployee.setPhoneNo(updatedEmployee.getPhoneNo());

		// EDUCATION UPDATE
		existingEmployee.getEducationDetails().clear();

		if (updatedEmployee.getEducationDetails() != null) {
			for (EducationDetail edu : updatedEmployee.getEducationDetails()) {
				edu.setEmployeeDetails(existingEmployee);
				existingEmployee.getEducationDetails().add(edu);
			}
		}

		employeeRepository.save(existingEmployee);
		return "Employee Updated Successfully";
	}

	@Override
	public void deleteEmployeeDetails(Long id) {
		if (!employeeRepository.existsById(id)) {
			throw new RuntimeException("Employee not found with id: " + id);
		}
		employeeRepository.deleteById(id);
	}

}
