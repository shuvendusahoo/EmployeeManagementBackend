package com.example.demo.Entity;

import java.time.LocalDate;

import com.example.demo.enums.Degree;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "education_details")
public class EducationDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "education_id")
	private Long educationId;

	@JoinColumn(name = "employee_id", nullable = false)
	@JsonBackReference
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	private EmployeeDetails employeeDetails;

	@NotBlank(message = "School/College is required")
	@Size(max = 150)
	private String schoolName;

	@NotNull(message = "Degree is required")
	@Enumerated(EnumType.STRING)
	private Degree degree;

	@Size(max = 100)
	private String fieldOfStudy;

	private LocalDate startDate;
	private LocalDate endDate;

	@Size(max = 20)
	private String grade;

	public Long getEducationId() {
		return educationId;
	}

	public void setEducationId(Long educationId) {
		this.educationId = educationId;
	}

	public EmployeeDetails getEmployeeDetails() {
		return employeeDetails;
	}

	public void setEmployeeDetails(EmployeeDetails employeeDetails) {
		this.employeeDetails = employeeDetails;
	}

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public Degree getDegree() {
		return degree;
	}

	public void setDegree(Degree degree) {
		this.degree = degree;
	}

	public String getFieldOfStudy() {
		return fieldOfStudy;
	}

	public void setFieldOfStudy(String fieldOfStudy) {
		this.fieldOfStudy = fieldOfStudy;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	@Override
	public String toString() {
		return "EducationDetail [educationId=" + educationId + ", employeeDetails=" + employeeDetails + ", schoolName="
				+ schoolName + ", degree=" + degree + ", fieldOfStudy=" + fieldOfStudy + ", startDate=" + startDate
				+ ", endDate=" + endDate + ", grade=" + grade + "]";
	}

	public EducationDetail() {
		super();
	}
	
	
}
