package com.sutherland.loandetails.repo;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sutherland.loandetails.dto.CreditScore;

@FeignClient(name = "creditscore-service")
public interface CreditScoreServiceProxy {
	@GetMapping(value = "/creditscore/bypancard/{pancard}")
	CreditScore getCreditScore(@PathVariable String pancard);
}
