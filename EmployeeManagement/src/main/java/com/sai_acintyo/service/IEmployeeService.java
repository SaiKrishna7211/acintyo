package com.sai_acintyo.service;


import java.util.List;

import org.springframework.data.domain.Page;

import com.sai_acintyo.dto.EmployeeRequestDTO;
import com.sai_acintyo.dto.EmployeeResponseDTO;

@SuppressWarnings("unused")
public interface IEmployeeService {
	
	EmployeeResponseDTO addEmployee(EmployeeRequestDTO emp);
	
	List<EmployeeResponseDTO> addAllEmployees(List<EmployeeRequestDTO> list);
	
	List<EmployeeResponseDTO> viewAllEmployees();
	
	EmployeeResponseDTO getEmployeeById(Integer id);
	
	void removeEmployee(Integer id);
	
	EmployeeResponseDTO updateEmployee(Integer id, EmployeeRequestDTO emp);
	
	Page<EmployeeResponseDTO> getEmployeesWithPagination(
	        int page, int size, String sortBy, String direction);
	
}
