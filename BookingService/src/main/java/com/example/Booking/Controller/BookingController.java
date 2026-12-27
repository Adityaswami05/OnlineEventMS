package com.example.Booking.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Booking.Entity.Booking;
import com.example.Booking.Service.BookingService;

@RestController
@RequestMapping("/api")
public class BookingController {

	private BookingService es;
	public BookingController(BookingService es) {
		this.es=es;
	}
	
	@GetMapping("/bookings")
	public List<Booking> getAll(){
		return es.getAll();
	}
	
	@PostMapping("/bookings")
	public String add(@RequestBody Booking e) {
		es.add(e);
		return "Event added!";
	}
	
	@GetMapping("/bookings/{s}")
	public List<Booking> getByName(@PathVariable String s) {
		return es.getByCusName(s);
	}
	
}
