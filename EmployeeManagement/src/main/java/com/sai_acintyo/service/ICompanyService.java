package com.sai_acintyo.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.sai_acintyo.dto.CompanyRequestDTO;
import com.sai_acintyo.dto.CompanyResponseDTO;

@SuppressWarnings("unused")
public interface ICompanyService {
	
	CompanyResponseDTO saveCompany(CompanyRequestDTO comp);
	
	List<CompanyResponseDTO> saveAllCompanies(List<CompanyRequestDTO> companies);
	
	CompanyResponseDTO getCompanyById(Integer id);
	
	List<CompanyResponseDTO> getAllCompanies();
	
	void removeCompanyById(Integer id);
	
	CompanyResponseDTO updateCompany(Integer id, CompanyRequestDTO company);
	
	Page<CompanyResponseDTO> getCompaniesWithPagination(
	        int page, int size, String sortBy, String direction);
}
