package com.example.Booking.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Booking.Entity.Booking;
import com.example.Booking.Repository.BookingRepossitory;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService{
	
	private BookingRepossitory er;
	public BookingServiceImpl(BookingRepossitory er) {
		this.er=er;
	}
	@Override
	public List<Booking> getAll() {
		// TODO Auto-generated method stub
		return er.findAll();
	}
	@Override
	@Transactional
	public void add(Booking e) {
		// TODO Auto-generated method stub
		er.save(e);
		
	}
	@Override
	public List<Booking> getByCusName(String s) {
		// TODO Auto-generated method stub
		return er.findByCustomerName(s);
	}
}
