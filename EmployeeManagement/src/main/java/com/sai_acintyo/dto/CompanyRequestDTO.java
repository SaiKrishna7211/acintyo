package com.sai_acintyo.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CompanyRequestDTO {
	
	@NotBlank(message = "Company name is required")
    @Size(min = 2, max = 100,
          message = "Company name must contain 2 to 100 characters")
	@Pattern(regexp = "^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$", message = "Name must contain only letters, spaces, hyphens or apostrophes")
	private String name;
	
	@NotBlank(message = "Company location is required")
    @Size(min = 2, max = 200,
          message = "Company location must contain 2 to 100 characters")
	private String location;
	
	@NotBlank(message = "Company status is required")
    @Pattern(regexp = "^(?i:Active|Inactive)$",
             message = "Company status must be Active or Inactive")
	private String status;
	
	@Valid
	private List<EmployeeRequestDTO> employees;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<EmployeeRequestDTO> getEmployees() {
		return employees;
	}

	public void setEmployees(List<EmployeeRequestDTO> employees) {
		this.employees = employees;
	}
	
	
	
}
