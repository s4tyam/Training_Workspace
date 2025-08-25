package com.sutherland.loandetails.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class LoanDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int loanId;

    @Column(unique = true, nullable = false)
    private String pancard;

    @Column(length = 40)
    private String custName;

    @Column
    private String email;

    @Column(length = 10)
    private String mobileNo;

    @Column
    private double montlyIncome;

    @Column
    private double loanAmount;

    @Column(columnDefinition = "date")
    private LocalDate dateApplied;
    
    @Column(columnDefinition = "date")
    private LocalDate dateSec;

    @Column(length = 15)
    private String loanStatus;

    @Column(length = 50)
    private String remarks;
    
    @Column(length = 4)
    private int creditScore;
    
    @Column(length = 12)
    private String aadharNo;
    
    
	public String getAadharNo() {
		return aadharNo;
	}

	public void setAadharNo(String aadharNo) {
		this.aadharNo = aadharNo;
	}

	public String getLoanStatus() {
		return loanStatus;
	}

	public void setLoanStatus(String loanStatus) {
		this.loanStatus = loanStatus;
	}

	public int getCreditScore() {
		return creditScore;
	}

	public void setCreditScore(int creditScore) {
		this.creditScore = creditScore;
	}

	public int getLoanId() {
		return loanId;
	}

	public void setLoanId(int loanId) {
		this.loanId = loanId;
	}

	public String getPancard() {
		return pancard;
	}

	public void setPancard(String pancard) {
		this.pancard = pancard;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public double getMontlyIncome() {
		return montlyIncome;
	}

	public void setMontlyIncome(double montlyIncome) {
		this.montlyIncome = montlyIncome;
	}

	public double getLoanAmount() {
		return loanAmount;
	}

	public void setLoanAmount(double loanAmount) {
		this.loanAmount = loanAmount;
	}

	public LocalDate getDateApplied() {
		return dateApplied;
	}

	public void setDateApplied(LocalDate dateApplied) {
		this.dateApplied = dateApplied;
	}

	public LocalDate getDateSec() {
		return dateSec;
	}

	public void setDateSec(LocalDate dateSec) {
		this.dateSec = dateSec;
	}


	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
    
    
}
