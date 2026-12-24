 package com.sai_acintyo.service;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sai_acintyo.dto.CompanyRequestDTO;
import com.sai_acintyo.dto.EmployeeRequestDTO;
import com.sai_acintyo.dto.EmployeeResponseDTO;
import com.sai_acintyo.entity.Company;
import com.sai_acintyo.entity.Employee;
import com.sai_acintyo.exception.BadRequestException;
import com.sai_acintyo.exception.DuplicateResourceException;
import com.sai_acintyo.exception.ResourceNotFoundException;
import com.sai_acintyo.repository.CompanyRepository;
import com.sai_acintyo.repository.EmployeeRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class EmployeeServiceImpl implements IEmployeeService {
	
	
	private EmployeeRepository empRepo;
	private CompanyRepository compRepo;
	

	public EmployeeServiceImpl(EmployeeRepository empRepo, CompanyRepository compRepo) {
		super();
		this.empRepo = empRepo;
		this.compRepo = compRepo;
	}
	private static final Logger log =
	        LoggerFactory.getLogger(EmployeeServiceImpl.class);

	@Override
	public EmployeeResponseDTO addEmployee(EmployeeRequestDTO empReqDTO) {
		// TODO Auto-generated method stub
		log.info("Employee Saving Operation is Started");
		
		Company company = resolveCompany(empReqDTO, false);
		
		Employee employee = convertToEmployee(empReqDTO);
		employee.setCompany(company);
		
		if (empRepo.existsByEmail(empReqDTO.getEmail())) {

		    throw new DuplicateResourceException(
		            "Employee already exists with email: " + empReqDTO.getEmail()
		    );
		}
		
		Employee savedEmployee = empRepo.save(employee);
		log.info("Employee saved successfully with ID : {}",savedEmployee.getId());
		
		return convertToEmployeeResponseDTO(savedEmployee);
	}

	@Override
	public List<EmployeeResponseDTO> addAllEmployees(List<EmployeeRequestDTO> list) {
		log.info("Multiple Employee Saving Operation is Started");
		checkDuplicateEmails(list);
		
		List<Employee> employees = new ArrayList<>();
		
		for (EmployeeRequestDTO employee : list) {
			
			if (empRepo.existsByEmail(employee.getEmail())) {

			    throw new DuplicateResourceException(
			            "Employee already exists with email: " + employee.getEmail()
			    );
			}
			
			Company comp = resolveCompany(employee, false);
			
			Employee emp = convertToEmployee(employee);
			
			emp.setCompany(comp);
			
			employees.add(emp);
        }
		List<Employee> savedEmployees = empRepo.saveAll(employees);
		
		List<EmployeeResponseDTO> responseList = new ArrayList<>();
		
		for(Employee employee : savedEmployees) {
			responseList.add(convertToEmployeeResponseDTO(employee));
		}
		log.info("Multiple Employee Saving Operation is Successfully Completed");

        return responseList;
	}

	@Override
	public List<EmployeeResponseDTO> viewAllEmployees() {
		// TODO Auto-generated method stub
		log.info("Retreiving all Employees");
		List<Employee> employees = empRepo.findAll();
		
		List<EmployeeResponseDTO> responseList = new ArrayList<>();
		
		for(Employee employee : employees) {
			responseList.add(convertToEmployeeResponseDTO(employee));
		}
		log.debug("All Employees are Retreived");
		return responseList;
	}

	@Override
	public EmployeeResponseDTO getEmployeeById(Integer id) {
		// TODO Auto-generated method stub
		log.info("Fetching Employee with ID : {}",id);
		Employee emp = empRepo.findById(id).orElseThrow(()->{
			log.warn("Employee Not Found with ID : {}",id);
			return new ResourceNotFoundException("Employee not found with ID: " + id);
		});
		log.debug("Employee Details Found for ID : {}",id);
		
		return convertToEmployeeResponseDTO(emp);
	}

	@Override
	public void removeEmployee(Integer id) {
		// TODO Auto-generated method stub
		log.info("Employee deletion started for id : {}",id);
		Employee emp = empRepo.findById(id).orElseThrow(()-> {
			log.warn("Cannot Delete.! Employee not Found : {}",id);
			return new ResourceNotFoundException("Employee not found with ID: " + id);
		});
		log.info("ID : {} Employee is Deleted Successfully",id);
		empRepo.delete(emp);
	}

	@Override
	public EmployeeResponseDTO updateEmployee(Integer id, EmployeeRequestDTO emp) {
		// TODO Auto-generated method stub
		log.info("Employee update started for ID: {}", id);
		Employee existingEmployee = empRepo.findById(id).orElseThrow(()->{
			log.warn("Cannot Update.! Employee not Found : {}",id);
			return new ResourceNotFoundException("Employee not found with ID: " + id);
		});
		existingEmployee.setDepartment(emp.getDepartment());
		existingEmployee.setSalary(emp.getSalary());
		existingEmployee.setStatus(emp.getStatus());
		
		if(emp.getCompanyId() != null || emp.getNewCompany() != null) {
			Company com =  resolveCompany(emp, false);
			existingEmployee.setCompany(com);
		}
		Employee updatedCompany = empRepo.save(existingEmployee);
		log.info("Employee updated successfully with ID: {}", id);
		
		return convertToEmployeeResponseDTO(updatedCompany);
	}
	
	@Override
	public Page<EmployeeResponseDTO> getEmployeesWithPagination(int page, int size, String sortBy, String direction) {
		// TODO Auto-generated method stub
		
		if(size<0) {
			throw new BadRequestException("Page Size Cannot be Negative");
		}
		List<String> allowedFields = List.of("id","email","salary","department","name","status");
		
		if(!allowedFields.contains(sortBy)) {
			throw new BadRequestException("Invalid sorting field : "+sortBy);
		}
		
		Sort.Direction sortDirection;
		
		try {
			sortDirection = Sort.Direction.fromString(direction);
		}catch(Exception e) {
			throw new BadRequestException("Sorting direction must be ASC or DESC");
		}
		
		Pageable pageable = PageRequest.of(
	            page,
	            size,
	            Sort.by(sortDirection, sortBy)
	    );

	    Page<Employee> employeePage = empRepo.findAll(pageable);

	    log.info(
	            "Retrieved employee page {} with size {}, sorted by {} {}",
	            page, size, sortBy, direction
	    );
		
		return employeePage.map(this::convertToEmployeeResponseDTO);
	}
	
	private Company resolveCompany(EmployeeRequestDTO empReqDTO, boolean allowCompany) {
		// TODO Auto-generated method stub
		log.info("Checking whether the company is existed or need to create new one");
		
		Integer compId = empReqDTO.getCompanyId();
		CompanyRequestDTO compDTO = empReqDTO.getNewCompany();
		
		if(compId !=null && compDTO != null) {
			log.warn("Provide Information about Company");
			throw new BadRequestException("Provide Either Company Id or New Company. NOT BOTH");
		}
		if(compId !=null) {
			return compRepo.findById(compId).orElseThrow(()-> {
				log.warn("Employee Not Found with ID : {}",compId);
				return new ResourceNotFoundException("Employee not found with ID: " + compId);
			});
		}
		if(compDTO !=null) {
			Company comp = new Company();
			
			comp.setName(compDTO.getName());
			comp.setLocation(compDTO.getLocation());
			comp.setStatus(compDTO.getStatus());
			
			log.info("New Company Record is Created");
			
			return compRepo.save(comp);
		}
		if(allowCompany) {
			return null;
		}
		
		throw new BadRequestException("Provide Provide either an existing companyId or newCompany details");
	}
	
	private Employee convertToEmployee(EmployeeRequestDTO empReqDTO) {
		// TODO Auto-generated method stub
		log.info("Entity Convertion Started");
		
		Employee emp = new Employee();
		
		emp.setName(empReqDTO.getName());
		emp.setEmail(empReqDTO.getEmail());
		emp.setDepartment(empReqDTO.getDepartment());
		emp.setSalary(empReqDTO.getSalary());
		emp.setStatus(empReqDTO.getStatus());
		log.info("Convertion Completed");
		
		return emp;
	}
	
	private EmployeeResponseDTO convertToEmployeeResponseDTO(Employee savedEmployee) {
		// TODO Auto-generated method stub
		log.info("Employee Response DTO convertion started");
		EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();
		
		responseDTO.setId(savedEmployee.getId());
		responseDTO.setName(savedEmployee.getName());
		responseDTO.setEmail(savedEmployee.getEmail());
		responseDTO.setDepartment(savedEmployee.getDepartment());
		responseDTO.setSalary(savedEmployee.getSalary());
		responseDTO.setStatus(savedEmployee.getStatus());
		
		if(savedEmployee.getCompany() != null) {
			responseDTO.setCompanyId(savedEmployee.getCompany().getId());
			responseDTO.setCompanyName(savedEmployee.getCompany().getName());
		}
		log.info("Convertion Completed");
		
		return responseDTO;
	}
	private void checkDuplicateEmails(List<EmployeeRequestDTO> list) {

	    Set<String> emails = new HashSet<>();

	    for (EmployeeRequestDTO empDTO : list) {

	        String email = empDTO.getEmail()
	                .trim()
	                .toLowerCase(Locale.ROOT);

	        if (!emails.add(email)) {

	            throw new DuplicateResourceException(
	                    "Duplicate email found in request: " + email
	            );
	        }
	    }

	    List<String> emailList = list.stream()
	            .map(emp -> emp.getEmail().trim().toLowerCase(Locale.ROOT))
	            .distinct()
	            .collect(Collectors.toList());

	    List<Employee> existingEmployees = empRepo.findByEmailIn(emailList);

	    if (!existingEmployees.isEmpty()) {

	        String duplicateEmail = existingEmployees.get(0).getEmail();

	        throw new DuplicateResourceException(
	                "Employee already exists with email: " + duplicateEmail
	        );
	    }
	}

}
