package com.example.Booking.Service;

import java.util.List;

import com.example.Booking.Entity.Booking;

public interface BookingService {
	
	public List<Booking> getAll();
	
	public void add(Booking e);
	
	public List<Booking> getByCusName(String s);
	
}
