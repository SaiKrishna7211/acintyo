package com.sai_acintyo.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sai_acintyo.dto.CompanyRequestDTO;
import com.sai_acintyo.dto.CompanyResponseDTO;
import com.sai_acintyo.dto.EmployeeRequestDTO;
import com.sai_acintyo.dto.EmployeeResponseDTO;
import com.sai_acintyo.entity.Company;
import com.sai_acintyo.entity.Employee;
import com.sai_acintyo.exception.BadRequestException;
import com.sai_acintyo.exception.ResourceNotFoundException;
import com.sai_acintyo.repository.CompanyRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class CompanyServiceImpl implements ICompanyService {

	private CompanyRepository compRepo;

	public CompanyServiceImpl(CompanyRepository companyRepo) {
		super();
		this.compRepo = companyRepo;
	}

	private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);

	@Override
	public CompanyResponseDTO saveCompany(CompanyRequestDTO compReqDTO) {
		// TODO Auto-generated method stub
		log.info("Company Saving Operation is Started");
		Company company = new Company();
		company.setName(compReqDTO.getName());
		company.setLocation(compReqDTO.getLocation());
		company.setStatus(compReqDTO.getStatus());

		List<Employee> employees = new ArrayList<>();

		if (compReqDTO.getEmployees() != null) {
			for (EmployeeRequestDTO empReqDTO : compReqDTO.getEmployees()) {
				Employee emp = new Employee();
				emp.setName(empReqDTO.getName());
				emp.setEmail(empReqDTO.getEmail());
				emp.setDepartment(empReqDTO.getDepartment());
				emp.setSalary(empReqDTO.getSalary());
				emp.setStatus(empReqDTO.getStatus());

				emp.setCompany(company);

				employees.add(emp);
			}
		}
		company.setEmployees(employees);

		Company savedCompany = compRepo.save(company);
		log.info("Company saved successfully with ID : {}", savedCompany.getId());

		return convertToCompanyResponseDTO(savedCompany);
	}

	@Override
	public List<CompanyResponseDTO> saveAllCompanies(List<CompanyRequestDTO> companiesReqDTO) {
		log.info("Multiple Company Saving Operation is Started");

		List<Company> companies = new ArrayList<>();

		for (CompanyRequestDTO compReq : companiesReqDTO) {
			Company comp = new Company();
			comp.setName(compReq.getName());
			comp.setLocation(compReq.getLocation());
			comp.setStatus(compReq.getStatus());

			List<Employee> emps = new ArrayList<>();

			if (compReq.getEmployees() != null) {
				for (EmployeeRequestDTO empReq : compReq.getEmployees()) {
					Employee emp = new Employee();

					emp.setName(empReq.getName());
					emp.setDepartment(empReq.getDepartment());
					emp.setEmail(empReq.getDepartment());
					emp.setSalary(empReq.getSalary());
					emp.setStatus(empReq.getStatus());

					emp.setCompany(comp);

					emps.add(emp);
				}
			}
			comp.setEmployees(emps);
			companies.add(comp);
		}
		List<Company> savedCompanies = compRepo.saveAll(companies);

		List<CompanyResponseDTO> responseList = new ArrayList<>();

		for (Company company : savedCompanies) {
			responseList.add(convertToCompanyResponseDTO(company));
		}
		log.info("Multiple Companies Saving Operation is Successfully Completed");
		return responseList;
	}

	@Override
	public CompanyResponseDTO getCompanyById(Integer id) {
		// TODO Auto-generated method stub
		log.info("Fetching Company with ID : {}", id);
		Company company = compRepo.findById(id).orElseThrow(() -> {
			log.warn("Company Not Found with ID : {}", id);
			return new ResourceNotFoundException("Company not found with ID: " + id);
		});
		log.debug("Company Details Found for ID : {}", id);
		return convertToCompanyResponseDTO(company);
	}

	@Override
	public List<CompanyResponseDTO> getAllCompanies() {
		// TODO Auto-generated method stub
		log.info("Retreiving all Companies");
		List<CompanyResponseDTO> responseList = new ArrayList<>();
		List<Company> companies = compRepo.findAll();
		for (Company company : companies) {
			responseList.add(convertToCompanyResponseDTO(company));
		}
		log.debug("All Companies are Retreived");
		return responseList;
	}

	@Override
	public void removeCompanyById(Integer id) {
		// TODO Auto-generated method stub
		log.info("Company deletion started for id : {}", id);
		Company comp = compRepo.findById(id).orElseThrow(() -> {
			log.warn("Cannot Delete.! Company not Found : {}", id);
			return new ResourceNotFoundException("Company not found with ID: " + id);
		});
		log.info("ID : {} Company is Deleted Successfully", id);
		compRepo.delete(comp);
	}

	@Override
	public CompanyResponseDTO updateCompany(Integer id, CompanyRequestDTO compReqDTO) {
		// TODO Auto-generated method stub
		log.info("Company update started for ID: {}", id);
		Company existingCompany = compRepo.findById(id).orElseThrow(() -> {
			log.warn("Cannot Delete.! Company not Found : {}", id);
			return new ResourceNotFoundException("Company not found with ID: " + id);
		});
		existingCompany.setStatus(compReqDTO.getStatus());
		existingCompany.setLocation(compReqDTO.getLocation());

		Company updatedCompany = compRepo.save(existingCompany);
		log.info("Company updated successfully with ID: {}", id);

		return convertToCompanyResponseDTO(updatedCompany);
	}
	
	@Override
	public Page<CompanyResponseDTO> getCompaniesWithPagination(int page, int size, String sortBy, String direction) {
		if (page < 0) {
	        throw new BadRequestException(
	                "Page number cannot be negative"
	        );
	    }

	    List<String> allowedFields = List.of(
	            "id", "name", "location", "status"
	    );

	    if (!allowedFields.contains(sortBy)) {
	        throw new BadRequestException(
	                "Invalid company sorting field: " + sortBy
	        );
	    }

	    Sort.Direction sortDirection;

	    try {
	        sortDirection = Sort.Direction.fromString(direction);
	    } catch (IllegalArgumentException ex) {
	        throw new BadRequestException(
	                "Sorting direction must be ASC or DESC"
	        );
	    }

	    Pageable pageable = PageRequest.of(
	            page,
	            size,
	            Sort.by(sortDirection, sortBy)
	    );

	    Page<Company> companyPage = compRepo.findAll(pageable);

	    log.info(
	            "Retrieved company page {} with size {}, sorted by {} {}",
	            page, size, sortBy, direction
	    );

	    return companyPage.map(this::convertToCompanyResponseDTO);
	}

	private CompanyResponseDTO convertToCompanyResponseDTO(Company company) {
		// TODO Auto-generated method stub
		log.info("Company Response DTO convertion started");
		CompanyResponseDTO responseDTO = new CompanyResponseDTO();

		responseDTO.setId(company.getId());
		responseDTO.setName(company.getName());
		responseDTO.setLocation(company.getLocation());
		responseDTO.setStatus(company.getStatus());

		List<EmployeeResponseDTO> employeeDTOs = new ArrayList<>();
		if (company.getEmployees() != null) {

			for (Employee emp : company.getEmployees()) {

				EmployeeResponseDTO empDTO = new EmployeeResponseDTO();
				empDTO.setId(emp.getId());
				empDTO.setName(emp.getName());
				empDTO.setDepartment(emp.getDepartment());
				empDTO.setEmail(emp.getEmail());
				empDTO.setSalary(emp.getSalary());
				empDTO.setStatus(emp.getStatus());

				if (emp.getCompany() != null) {
					empDTO.setCompanyId(emp.getCompany().getId());
					empDTO.setCompanyName(emp.getCompany().getName());
				}
				employeeDTOs.add(empDTO);
			}
		}
		responseDTO.setEmployees(employeeDTOs);
		log.info("Convertion Completed");
		return responseDTO;
	}

}
