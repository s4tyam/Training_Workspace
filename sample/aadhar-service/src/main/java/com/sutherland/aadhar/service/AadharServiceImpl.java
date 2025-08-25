package com.sutherland.aadhar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sutherland.aadhar.entity.AadharDetails;
import com.sutherland.aadhar.repo.AadharServiceRepo;

@Service
public class AadharServiceImpl implements AadharService{
	
	@Autowired
	AadharServiceRepo repo;
	
	@Override
	public AadharDetails getAadharDetailsByAadharNumber(String AadharNo) {
		Optional<AadharDetails> user = repo.findById(AadharNo);
		if(user.isEmpty()) {
			return null;
		}
		return user.get();
	}

	@Override
	public void createUser(AadharDetails user) {
		repo.save(user);
	}

	@Override
	public List<AadharDetails> getAllUser() {
		List<AadharDetails> list = repo.findAll();
		return list;
	}

}
