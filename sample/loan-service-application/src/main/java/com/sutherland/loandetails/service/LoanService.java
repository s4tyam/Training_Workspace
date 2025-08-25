package com.sutherland.loandetails.service;

import java.util.List;

import com.sutherland.loandetails.entity.LoanDetails;

public interface LoanService {
	String applyLoan(LoanDetails loan);
	List<LoanDetails> getAllUser();
	LoanDetails checkedLoanStatus(int loanId);
	String verifyLoanApplication(int loanId);
}
