package com.sutherland.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sample")
public class SampleController {
	@GetMapping
	public String welcome() {
		return "Welcome to Spring Boot its in the SampleController";
	}
	
	@GetMapping("/getreq")
	public String anotherGet() {
		return "Another controller in the Sample Controller";
	}
	
	@PostMapping
	public String postExample() {
		return "This is the Post Method in SampleController class";
	}
	
	@DeleteMapping
	public String deleteExample() {
		return "This is the Delete request";
	}
	
	@PutMapping
	public String putEaxmple() {
		return "This is the put Example";
	}
}
