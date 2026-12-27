package com.example.Booking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Booking.Entity.Booking;
import java.util.List;


public interface BookingRepossitory  extends JpaRepository<Booking, Integer>{

	public List<Booking> findByCustomerName(String customerName);
	
}
