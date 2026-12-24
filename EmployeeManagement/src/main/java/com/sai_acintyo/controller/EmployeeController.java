package com.sai_acintyo.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sai_acintyo.dto.EmployeeRequestDTO;
import com.sai_acintyo.dto.EmployeeResponseDTO;
import com.sai_acintyo.service.IEmployeeService;

import jakarta.validation.Valid;

@SuppressWarnings("unused")
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	
	private IEmployeeService employeeService;

	public EmployeeController(IEmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}
	
	@PostMapping("/add")
	public EmployeeResponseDTO saveEmployee(@Valid @RequestBody EmployeeRequestDTO employee) {
		return employeeService.addEmployee(employee);
	}
	
	@PostMapping("/addAll")
	public List<EmployeeResponseDTO> saveAllEmployees(@Valid @RequestBody List<@Valid EmployeeRequestDTO> list){
		return employeeService.addAllEmployees(list);
	}
	
	@GetMapping("/{id}")
	public EmployeeResponseDTO fetchEmployeeById(@PathVariable Integer id) {
		return employeeService.getEmployeeById(id);
	}
	
	@GetMapping("/all")
	public List<EmployeeResponseDTO> fetchAllEmployees(){
		return employeeService.viewAllEmployees();
	}
	
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable Integer id) {
		employeeService.removeEmployee(id);
		return "Employee deleted Successfully";
	}
	
	@PutMapping("/{id}")
	public EmployeeResponseDTO updateEmployee(@PathVariable Integer id,@Valid @RequestBody EmployeeRequestDTO emp) {
		return employeeService.updateEmployee(id, emp);
	}
	
	@GetMapping("/page")
	public Page<EmployeeResponseDTO> getEmployeesWithPagination(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size,
	        @RequestParam(defaultValue = "id") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {

	    return employeeService.getEmployeesWithPagination(
	            page, size, sortBy, direction
	    );
	}
}
