package com.home_service.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.home_service.user.model.Booking;
import com.home_service.user.model.BookingDTO;
import com.home_service.user.model.BookingRequest;
import com.home_service.user.model.MyUserDetails;
import com.home_service.user.model.User;
import com.home_service.user.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {

	@Autowired
	BookingService bookingService;
	
	@PostMapping("/create")
	public ResponseEntity<String> createBooking(@RequestBody BookingRequest booking) {
		try {
			bookingService.createBooking(booking.getUserId(), booking.getProviderId(),booking.getBookingType(), booking.getNotes());
		}catch(Exception err) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create booking"+err.getMessage());
		}
		
		return ResponseEntity.ok("Booking created");
	}
	
	@GetMapping("/all")
	public List<Booking> getAllBookings(){
		return bookingService.getAllBookings();
	}
	
	@GetMapping("/user")
	public List<BookingDTO> getUserBookings(Authentication authentication){
		MyUserDetails userDetails =
	            (MyUserDetails) authentication.getPrincipal();
		Long userId = userDetails.getUserEntity().getId();
		return bookingService.getUserBookings(userId);
	}
}
