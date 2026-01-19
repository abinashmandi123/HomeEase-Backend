package com.home_service.user.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class BookingDTO implements Serializable{

	private Long id;

    // User details
    private Long userId;
    private String userName;

    // Service Provider details
    private Long serviceProviderId;
    private String serviceProviderName;

    private String bookingType;
    private LocalDateTime bookingDate;
    private BookingStatus status;
    private String notes;
}
