package com.sutherland.loandetails.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sutherland.loandetails.entity.LoanDetails;
import com.sutherland.loandetails.service.LoanServiceImpl;

@RestController
@RequestMapping("/loanservice")
public class LoanServiceController {
	
	@Autowired
	LoanServiceImpl service;
	
	@PostMapping("/createNew")
	public void newCustomer(LoanDetails loan) {
		service.applyLoan(loan);
	}
	
	@GetMapping("/getAll")
	public List<LoanDetails> getAllUser(){
		return service.getAllUser();
	}
	
	@GetMapping("/verify/{verifyById}")
	public String verifyUser(int verifyById) {
		return service.verifyLoanApplication(verifyById);
	}
}
