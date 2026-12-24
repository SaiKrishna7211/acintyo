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

import com.sai_acintyo.dto.CompanyRequestDTO;
import com.sai_acintyo.dto.CompanyResponseDTO;
import com.sai_acintyo.service.ICompanyService;

import jakarta.validation.Valid;


@SuppressWarnings("unused")
@RestController
@RequestMapping("/api/companies")
public class CompanyController {
	
	private ICompanyService compService;

	public CompanyController(ICompanyService compService) {
		super();
		this.compService = compService;
	}
	
	@PostMapping("/add")
	public CompanyResponseDTO addCompany(@Valid @RequestBody CompanyRequestDTO company) {
		return compService.saveCompany(company);
	}
	
	@GetMapping("/{id}")
	public CompanyResponseDTO getMethodName(@PathVariable Integer id) {
		return compService.getCompanyById(id);
	}
	
	@GetMapping("/all")
	public List<CompanyResponseDTO> getAllCompanies(){
		return compService.getAllCompanies();
	}
	
	@PostMapping("/addAll")
	public List<CompanyResponseDTO> addAllCompanies(@Valid @RequestBody List<@Valid CompanyRequestDTO> companies){
		return compService.saveAllCompanies(companies);
	}
	
	@DeleteMapping("/{id}")
	public String deleteCompany(@PathVariable Integer id) {
		compService.removeCompanyById(id);
		return "Company deleted Successfully";
	}
	
	@PutMapping("/{id}")
	public CompanyResponseDTO updateCompany(@PathVariable Integer id,@Valid @RequestBody CompanyRequestDTO comp) {
		return compService.updateCompany(id, comp);
	}
	
	@GetMapping("/page")
	public Page<CompanyResponseDTO> getCompaniesWithPagination(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size,
	        @RequestParam(defaultValue = "id") String sortBy,
	        @RequestParam(defaultValue = "asc") String direction) {

	    return compService.getCompaniesWithPagination(
	            page, size, sortBy, direction
	    );
	}
}
