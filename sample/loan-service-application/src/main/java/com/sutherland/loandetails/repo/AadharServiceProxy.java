package com.sutherland.loandetails.repo;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sutherland.loandetails.dto.AadharDetails;

@FeignClient(value = "aadhar-service")
public interface AadharServiceProxy {
	@GetMapping("/aadhar/getUser/{aadharNo}")
	AadharDetails getUserByAadhar(@PathVariable String aadharNo);
}
