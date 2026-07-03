package com.pranjal.TrackApplicationApproval.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranjal.TrackApplicationApproval.models.Userdetails;

@Repository
public interface TrackApplicationApprovalUserRepo extends JpaRepository<Userdetails, String>{

	Userdetails findByUserid(String userid);

	Userdetails findByUsername(String usernameString);


}
