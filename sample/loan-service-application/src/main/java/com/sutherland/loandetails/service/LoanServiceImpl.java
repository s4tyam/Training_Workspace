package com.sutherland.loandetails.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.sutherland.loandetails.dto.AadharDetails;
import com.sutherland.loandetails.dto.CreditScore;
import com.sutherland.loandetails.entity.LoanDetails;
import com.sutherland.loandetails.repo.AadharServiceProxy;
import com.sutherland.loandetails.repo.CreditScoreServiceProxy;
import com.sutherland.loandetails.repo.LoanRepo;

@Service
public class LoanServiceImpl implements LoanService{
	@Autowired
	LoanRepo repo;
	
	@Autowired
	RestTemplate templete;
	
	@Autowired
	CreditScoreServiceProxy proxy;
	
	@Autowired
	AadharServiceProxy adharProxy;
	
	@Override
	public String applyLoan(LoanDetails loan) {
		AadharDetails user = adharProxy.getUserByAadhar(loan.getAadharNo());
		if(user == null) {
			return "User with given Aadhar not found";
		}
		loan.setDateApplied(LocalDate.now());
		loan.setDateSec(null);
		loan.setLoanStatus("Applied");
		repo.save(loan);
		return "Application Accepted for loan";
	}

	@Override
	public List<LoanDetails> getAllUser() {
		List<LoanDetails> all = repo.findAll();
		return all;
	}

	@Override
	public LoanDetails checkedLoanStatus(int loanId) {
		Optional<LoanDetails> lon = repo.findById(loanId);
		return lon.get();
	}

	@Override
	public String verifyLoanApplication(int loanId) {
		Optional<LoanDetails> optional = repo.findById(loanId);
		LoanDetails details = optional.get();
		
		// String url = "http://localhost:8182/creditscore/bypancard/" + details.getPancard();
//		String url = "http://creditscore-service/creditscore/bypancard/" + details.getPancard();
//		CreditScore score = templete.getForObject(url, CreditScore.class);
		
		CreditScore score = proxy.getCreditScore(details.getPancard());
		System.out.println(score);
		details.setCreditScore(score.getScore());
		if(details.getCreditScore() > 600) {
			details.setLoanStatus("Approved");
			details.setDateSec(LocalDate.now());
		}else {
			details.setLoanStatus("Rejected");
			details.setRemarks("Credit Score is less < 600. So Loan Approval is rejected");
		}
		repo.save(details);
		System.out.println(details);
		return "Updated";
	}

	

}
