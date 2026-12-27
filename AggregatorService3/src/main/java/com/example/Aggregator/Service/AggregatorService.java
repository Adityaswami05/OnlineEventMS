package com.example.Aggregator.Service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class AggregatorService {

	private RestClient rc;
	public AggregatorService(RestClient.Builder b) {
		this.rc=b.build();
	}
	
	public Map<String, Object> getAll(){
//		Object[] event = rc.get()
//				.uri("http://EVENTSERVICE/api/events")
//				.retrieve()
//				.body(Object[].class);
		
		Object[] booking = rc.get()
				.uri("http://BOOKINGSERVICE/api/bookings")
				.retrieve()
				.body(Object[].class);
		
		return Map.of("booking",booking);
	}
	
	public Map createEvent(Map event) {

        return rc.post()
                .uri("http://EVENTSERVICE/api/events")
                .body(event)
                .retrieve()
                .body(Map.class);
    }

    public Map createBooking(Map booking) {

        return rc.post()
                .uri("http://BOOKINGSERVICE/api/bookings")
                .body(booking)
                .retrieve()
                .body(Map.class);
    }
	
}
