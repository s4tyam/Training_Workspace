package com.sutherland.loandetails.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sutherland.loandetails.entity.LoanDetails;

@Repository
public interface LoanRepo extends JpaRepository<LoanDetails, Integer>{
	
}
