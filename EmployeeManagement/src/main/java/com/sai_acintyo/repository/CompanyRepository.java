package com.sai_acintyo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sai_acintyo.entity.Company;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Integer> {

}
