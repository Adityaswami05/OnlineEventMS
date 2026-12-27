package com.example.Aggregator.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Aggregator.Service.AggregatorService;

@RestController
@RequestMapping("/api")
public class AggregatorController {
	
	private  AggregatorService as;
	AggregatorController(AggregatorService as) {
		this.as = as;
	}
	
	@GetMapping("/aggregate")
	public Map<String, Object> getAll(){
		return as.getAll();
	}

}
