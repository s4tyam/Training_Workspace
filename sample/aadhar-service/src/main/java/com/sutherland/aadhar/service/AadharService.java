package com.sutherland.aadhar.service;

import java.util.List;

import com.sutherland.aadhar.entity.AadharDetails;

public interface AadharService {
	AadharDetails getAadharDetailsByAadharNumber(String AadharNo);
	void createUser(AadharDetails user);
	List<AadharDetails> getAllUser();
}
