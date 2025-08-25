package com.sutherland.aadhar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sutherland.aadhar.entity.AadharDetails;
import com.sutherland.aadhar.service.AadharService;

@RestController
@RequestMapping("/aadhar")
public class AadharServiceController {
	
	@Autowired
	AadharService ser;
	
	@GetMapping("/getAllUser")
	public List<AadharDetails> getAllUser(){
		return ser.getAllUser();
	}
	
	@PostMapping("/createUser")
	public void createUser(AadharDetails user) {
		ser.createUser(user);
	}
	
	@GetMapping("/getUser/{aadharNo}")
	public AadharDetails getUserByAadharNo(@PathVariable String aadharNo) {
		return ser.getAadharDetailsByAadharNumber(aadharNo);
	}
}
