package com.home_service.user.service;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home_service.user.model.Booking;
import com.home_service.user.model.BookingStatus;
import com.home_service.user.model.ServiceProvider;
import com.home_service.user.model.User;
import com.home_service.user.repository.BookingRepository;
import com.home_service.user.repository.ServiceProviderRepository;
import com.home_service.user.repository.UserRepository;


@Service
public class BookingService {
	
	@Autowired
	BookingRepository bookingRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	ServiceProviderRepository providerRepository;

	public Booking createBooking(Long userId, Long providerId,String bookingType, String notes) {
		User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
		ServiceProvider provider=providerRepository.findById(providerId).orElseThrow(()->new RuntimeException("Service Provider not found"));
		
		Booking booking=new Booking();
		booking.setUser(user);
		booking.setServiceProvider(provider);
		booking.setBookingType(bookingType);
		booking.setStatus(BookingStatus.PENDING);
		booking.setBookingDate(LocalDateTime.now());
		booking.setNotes(notes);
		
		//save booking
		return bookingRepository.save(booking);
	}

	public List<Booking> getAllBookings() {
		// TODO Auto-generated method stub
		return bookingRepository.findAll();
	}

	public List<Booking> getUserBookings(Long userId) {
		// TODO Auto-generated method stub
		return bookingRepository.findByUserId(userId);
	}
}
