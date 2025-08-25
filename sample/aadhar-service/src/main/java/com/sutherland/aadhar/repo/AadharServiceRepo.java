package com.sutherland.aadhar.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sutherland.aadhar.entity.AadharDetails;

@Repository
public interface AadharServiceRepo extends JpaRepository<AadharDetails, String>{

}
