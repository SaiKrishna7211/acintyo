package com.sai_acintyo.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sai_acintyo.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
	boolean existsByEmail(String email);
	
	List<Employee> findByEmailIn(Collection<String> emails);
}
