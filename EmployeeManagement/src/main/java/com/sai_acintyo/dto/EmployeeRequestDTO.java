package com.sai_acintyo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EmployeeRequestDTO {

	

	@Size(min = 2, max = 50, message = "Name must be in between 2-50 characters")
	@NotBlank(message = "Employee Name is Required")
	@Pattern(regexp = "^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$", message = "Name must contain only letters, spaces, hyphens or apostrophes")
	private String name;

	@Size(min = 2, max = 30, message = "Departent must be in between 2-50 characters")
	@NotBlank(message = "Department is Required")
	private String department;

	@DecimalMin(value = "5000.00", message = "Salary must be at least 5000")
	@DecimalMax(value = "10000000.00", message = "Salary cannot more than 10000000")
	private Double salary;

	@Email(message = "Please Provide a Valid Email")
	@Size(max = 100, message = "Email Cannot Exceeds More Than 100 Characters")
	@NotBlank(message = "Email is Required")
	private String email;

	@NotBlank(message = "Employee Status is Required")
	@Pattern(regexp = "^(?i:Active|Inactive)$", message = "Employee Status Either Active or Inactive")
	private String status;

	private Integer companyId;

	@Valid
	private CompanyRequestDTO newCompany;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Integer companyId) {
		this.companyId = companyId;
	}

	public CompanyRequestDTO getNewCompany() {
		return newCompany;
	}

	public void setNewCompany(CompanyRequestDTO newCompany) {
		this.newCompany = newCompany;
	}

}
