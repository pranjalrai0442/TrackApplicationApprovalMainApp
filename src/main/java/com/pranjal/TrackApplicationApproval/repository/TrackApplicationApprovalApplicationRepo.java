package com.pranjal.TrackApplicationApproval.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranjal.TrackApplicationApproval.models.ApplicationDetails;

@Repository
public interface TrackApplicationApprovalApplicationRepo extends JpaRepository<ApplicationDetails, Integer>{

	ApplicationDetails findByUsername(String username);

	List<ApplicationDetails> findByPendingBy(String pending_);

	List<ApplicationDetails> findByPendingByAndDepartmentAndStatus(String designation, String department,
			String string);

	List<ApplicationDetails> findByAppliedBy(String usernameString);

	ApplicationDetails findByAppid(int appid);

}
