package com.sai_acintyo.dto;

import java.util.List;

public class CompanyResponseDTO {
	
	private Integer id;
	private String name;
	private String location;
	private String status;
	
	private List<EmployeeResponseDTO> employees;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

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

	public List<EmployeeResponseDTO> getEmployees() {
		return employees;
	}

	public void setEmployees(List<EmployeeResponseDTO> employees) {
		this.employees = employees;
	}
	
	
}
