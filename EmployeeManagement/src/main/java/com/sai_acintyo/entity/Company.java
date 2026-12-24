package com.sai_acintyo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name="acintyo_company_firstProj")
public class Company {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String location;
	private String status;
	
	@OneToMany(mappedBy = "company", cascade = CascadeType.ALL,orphanRemoval = true)
	@JsonManagedReference
	private List<Employee> employees;

	public Company(Integer id, String name, String location, String status, List<Employee> employees) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.status = status;
		this.employees = employees;
	}
	

	public Company(Integer id, String name, String location, String status) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.status = status;
	}


	public Company() {
		super();
	}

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

	public List<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}

	@Override
	public String toString() {
		return "Company [id=" + id + ", name=" + name + ", location=" + location + ", status=" + status + ", employees="
				+ employees + "]";
	}
	
	
}
