package com.home_service.user.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {

	private Long userId;
	private Long providerId;
	private String providerName;
	private String BookingType;
	private String notes;
	
}
