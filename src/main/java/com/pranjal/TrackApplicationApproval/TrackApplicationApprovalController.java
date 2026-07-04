package com.pranjal.TrackApplicationApproval;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.pranjal.TrackApplicationApproval.models.ApplicationDetails;
import com.pranjal.TrackApplicationApproval.models.Userdetails;
import com.pranjal.TrackApplicationApproval.service.TrackApplicationApprovalService;


@RestController
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class TrackApplicationApprovalController {

	@Autowired
	TrackApplicationApprovalService serv;
	
	/*
	 * @Autowired AiSupportService aiSupportService;
	 */
	
	@Autowired
	RestTemplate restTemplate;

	@GetMapping("/")
	public String greet() {
		return "Hello Guys";
	}
	
	@GetMapping("/register")
	public String registeruser(@AuthenticationPrincipal OAuth2User oauthUser,@RequestParam String name,@RequestParam String department,@RequestParam String designation,@RequestParam String userid) {
		return (serv.register(oauthUser,name,designation,department,userid));
	}
	
	@GetMapping("/viewStatus/{appid}")
	public ApplicationDetails viewstatus(@AuthenticationPrincipal OAuth2User oauthUser,@PathVariable int appid) {
		/*
		 * String s =oauthUser.getAttribute("email"); System.out.print(s);
		 */
		
		return (serv.showstatus(oauthUser,appid));
		
	}
	
	
	@GetMapping("/pending")
	public List<ApplicationDetails> viewpending(@AuthenticationPrincipal OAuth2User oauthUser){
		
		return serv.getPendingRequests(oauthUser);
		
	}
	
	
	@PutMapping("/pending/{appid}/approve")
	public ResponseEntity<String> updateRequest(@AuthenticationPrincipal OAuth2User oauthUser,@PathVariable int appid) {
		
		
		 serv.approverequest(oauthUser,appid);
		 return ResponseEntity.ok("Approved");
		
		
	}
	
	
	@PutMapping("/pending/{appid}/reject")
	public ResponseEntity<String> rejectRequest(@AuthenticationPrincipal OAuth2User oauthUser,@PathVariable int appid) {
		
		 serv.rejectrequest(oauthUser,appid);
		 return ResponseEntity.ok("Rejected");
		
		
	}
	
	
	@GetMapping("/myapplications")
	public ResponseEntity<List<ApplicationDetails>> myapplications(@AuthenticationPrincipal OAuth2User oauthuser){
		
		return new ResponseEntity<>(serv.getmyapplications(oauthuser),HttpStatus.OK);
	}
	
//	@GetMapping("/aisupport/{message}")
//	public String aisupport(@PathVariable String message){
//		
//		return aiSupportService.AIsupport(message);
//		
//	}
	
	
	@GetMapping("/aisupport/{message}")
	public String aisupport(@PathVariable String message) {
	    String url = "http://localhost:8081/aisupport/" + message;
	    return restTemplate.getForObject(url, String.class);
	}
	
	@PostMapping("/submit")
    public ResponseEntity<String> submitApplication(
            @AuthenticationPrincipal OAuth2User oAuth2User,
            @RequestParam String detailString) {

        return serv.submitApplication(oAuth2User, detailString);
    }
	
	@GetMapping("/me")
	public Userdetails me(@AuthenticationPrincipal OAuth2User oauthUser) {
	    return serv.checkUserdetails(oauthUser);
	}
	
	@GetMapping("/getappdetails/{appid}")
	public ApplicationDetails appdetails(@PathVariable int appid) {
		return serv.appdetails(appid);
	}
	
	
	
	
	
	
}
