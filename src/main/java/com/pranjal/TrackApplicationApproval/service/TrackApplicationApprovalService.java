package com.pranjal.TrackApplicationApproval.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.pranjal.TrackApplicationApproval.models.ApplicationDetails;
import com.pranjal.TrackApplicationApproval.models.Userdetails;
import com.pranjal.TrackApplicationApproval.repository.TrackApplicationApprovalApplicationRepo;
import com.pranjal.TrackApplicationApproval.repository.TrackApplicationApprovalUserRepo;

@Service
public class TrackApplicationApprovalService {

	@Autowired
	TrackApplicationApprovalUserRepo userrepo;
	
	@Autowired
	TrackApplicationApprovalApplicationRepo applicationRepo;
	

	
	

	
	public String register(OAuth2User oauthuser) {
		// TODO Auto-generated method stub
		String username = oauthuser.getAttribute("email");
		
		if(userrepo.findById(username).isEmpty()){
			Userdetails user = new Userdetails();
			user.setUsername(username);
			userrepo.save(user);
			return "Registered";
		}
		else {
			return "Already registred";
		}
		//return null;
	}
	
	
	public ApplicationDetails appdetails(int appid) {
		// TODO Auto-generated method stub
		
		 ApplicationDetails application = applicationRepo.findByAppid(appid);
		 if (application == null) {
		        throw new RuntimeException("Application not found");
		    }
		return application;
		
	    //return details;
		//return null;
	}
	

	public ApplicationDetails showstatus(OAuth2User oauthUser,int appid) {
		// TODO Auto-generated method stub
		
		String appusername = oauthUser.getAttribute("email");
		
		 if (appusername == null) {
		        throw new IllegalStateException("OAuth2 user email not available");
		    }
		 
		 ApplicationDetails application = applicationRepo.findByAppid(appid);
		 if (application == null) {
		        throw new RuntimeException("Application not found");
		    }
		 
		 if((application.getAppliedBy()).equals(appusername)) {
			 return application;
		 }
		 else {
			 throw new RuntimeException("You cant see this application");
		 }
		
	    //return details;
		//return null;
	}
	
	

	public List<ApplicationDetails> getPendingRequests(OAuth2User oauthUser) {

	    String username = oauthUser.getAttribute("email");

	    Userdetails user = userrepo.findById(username)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    return applicationRepo.findByPendingByAndDepartmentAndStatus(
	            user.getDesignation(),
	            user.getDepartment(),
	            "PENDING");
	}
	
	

	public void approverequest(OAuth2User oauthUser, int appid) {
		// TODO Auto-generated method stub
		
		String username = oauthUser.getAttribute("email");
		Userdetails user = userrepo.findById(username)
				.orElseThrow(()-> new RuntimeException("User not found"));
		
		String designation=user.getDesignation();
		
		ApplicationDetails application = applicationRepo.findById(appid).orElseThrow(()-> new RuntimeException("no application"));
		if (!application.getStatus().equals("PENDING")) {
		    throw new RuntimeException("Application is not in pending state");
		}
		if (!designation.equals(application.getPendingBy())) {
	        throw new RuntimeException("Not authorized to approve this application");
	    }		
		//application.setStatus("APPROVED");
		
		if(application.getPendingLevel()<4) {
			application.setPendingLevel(application.getPendingLevel()+1);
			switch (application.getPendingLevel()) {
			case 2: {
				application.setPendingBy("H.O.D");
				break;
			}
			case 3:{
				application.setPendingBy("Dean");
				break;
			}
			case 4:{
				application.setStatus("APPROVED");
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + application.getPendingLevel());
			}
		}
		
		applicationRepo.save(application);
		
		//return "done";
	}
	
	
	

	public void rejectrequest(OAuth2User oauthUser, int appid) {
		// TODO Auto-generated method stub
		
		String username = oauthUser.getAttribute("email");
		Userdetails user = userrepo.findById(username).orElseThrow(()->new RuntimeException("UsernotFound"));
		ApplicationDetails application = applicationRepo.findById(appid).orElseThrow(()-> new RuntimeException("no application"));
		String designation = user.getDesignation();
		
		if (!application.getStatus().equals("PENDING")) {
		    throw new RuntimeException("Application is not in pending state");
		}
		if(!(designation.equals(application.getPendingBy()))){
			throw new RuntimeException("You are not athorized to reject this application");
		}
		application.setStatus("REJECTED");
		applicationRepo.save(application);
			
	}



	public List<ApplicationDetails> getmyapplications(OAuth2User oauthuser) {
		// TODO Auto-generated method stub
		
		String usernameString = oauthuser.getAttribute("email");
		List<ApplicationDetails> applicationsDetails=applicationRepo.findByAppliedBy(usernameString);
		
		return applicationsDetails;
		
		
		
	}
	
	public Userdetails getUserdetails(String userid) {
		
		return userrepo.findByUserid(userid);
		
	}



	
	
	
	
	
	
	
	
	
	

}
