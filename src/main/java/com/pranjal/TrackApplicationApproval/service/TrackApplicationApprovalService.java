package com.pranjal.TrackApplicationApproval.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
	

	
	

	
	public String register(OAuth2User oauthuser, String name, String designation, String department, String userid) {
		// TODO Auto-generated method stub
		String username = oauthuser.getAttribute("email");
		
		if(userrepo.findById(username).isEmpty()){
			Userdetails user = new Userdetails();
			user.setDepartment(department);
			user.setDesignation(designation);
			user.setName(name);
			user.setUserid(userid);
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
	            "Pending");
	}
	
	

	public void approverequest(OAuth2User oauthUser, int appid) {
		// TODO Auto-generated method stub
		
		String username = oauthUser.getAttribute("email");
		Userdetails user = userrepo.findById(username)
				.orElseThrow(()-> new RuntimeException("User not found"));
		
		String designation=user.getDesignation();
		
		ApplicationDetails application = applicationRepo.findById(appid).orElseThrow(()-> new RuntimeException("no application"));
		if (!application.getStatus().equals("Pending")) {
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
				application.setStatus("Approved");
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
		
		if (!application.getStatus().equals("Pending")) {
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

	public Userdetails checkUserdetails(OAuth2User oAuth2User) {
		
		String usernameString=oAuth2User.getAttribute("email");
		return userrepo.findByUsername(usernameString);
		
	}

	public ResponseEntity<String> submitApplication(
	        OAuth2User oAuth2User,
	        String detailString) {

	    String email = oAuth2User.getAttribute("email");

	    Userdetails user = userrepo.findByUsername(email);
	    
	    
	    ApplicationDetails application = new ApplicationDetails();

	    
	    if (user == null) {
	        return ResponseEntity.badRequest().body("User is not registered.");
	    }

	    // Applicant details
	    application.setUsername(user.getName());
	    application.setAppliedBy(user.getUsername());
	    application.setStatus("Pending");
	    application.setDetails(detailString);
	    application.setDepartment(user.getDepartment());

	    switch (user.getDesignation().toLowerCase()) {

	        case "student":
	            application.setPendingLevel(1);
	            application.setPendingBy("Coordinator");
	            break;

	        case "coordinator":
	            application.setPendingLevel(2);
	            application.setPendingBy("HOD");
	            break;

	        case "hod":
	            application.setPendingLevel(3);
	            application.setPendingBy("Dean");
	            break;

	        case "dean":
	            return ResponseEntity.badRequest()
	                    .body("Dean is the final authority. No higher approval exists.");

	        default:
	            return ResponseEntity.badRequest()
	                    .body("Invalid designation.");
	    }

	    applicationRepo.save(application);

	    return ResponseEntity.ok("Application submitted successfully.");
	}
	
	
	
	
	
	
	
	
	
	

}
