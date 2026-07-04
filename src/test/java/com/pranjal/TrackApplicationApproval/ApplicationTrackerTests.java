package com.pranjal.TrackApplicationApproval;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.pranjal.TrackApplicationApproval.models.ApplicationDetails;
import com.pranjal.TrackApplicationApproval.repository.TrackApplicationApprovalApplicationRepo;
import com.pranjal.TrackApplicationApproval.repository.TrackApplicationApprovalUserRepo;
import com.pranjal.TrackApplicationApproval.service.TrackApplicationApprovalService;


@ExtendWith(MockitoExtension.class)
public class ApplicationTrackerTests{
	
	
	@Mock
	TrackApplicationApprovalApplicationRepo applicationApprovalApplicationRepo;
	
	@Mock
	TrackApplicationApprovalUserRepo userRepo;
	
	@InjectMocks
	TrackApplicationApprovalService service2;
	

	@Test
	void CheckingAppdetailsmethod() {
		
		ApplicationDetails applicationDetails = new ApplicationDetails();
		applicationDetails.setStatus("Pending");
		
		when(applicationApprovalApplicationRepo.findByAppid(2)).thenReturn(applicationDetails);
		
		ApplicationDetails app=service2.appdetails(2);
		
		assertEquals("Pending", app.getStatus());
		
	}
	
//	@Test
//    void appdetails_shouldThrowException_whenNotFound() {
//        // Arrange
//        when(applicationRepo.findByAppid(99)).thenReturn(null);
//
//        // Act & Assert
//        assertThrows(RuntimeException.class, () -> service.appdetails(99));
//    }
	
	@Test
	void exceptionforNotfound() {
		
		when(applicationApprovalApplicationRepo.findByAppid(99)).thenReturn(null);
		
		assertThrows(RuntimeException.class,()->service2.appdetails(99));
		
	}
	
	
	
}
