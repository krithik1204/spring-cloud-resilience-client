package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	
	@GetMapping("/users")
	public String usersList() {
		return "users";
	}
	
	@GetMapping("/usersBulk")
	public String usersBulkList() {
		return "usersBulk";
	}
	
	@GetMapping("/rateUsers")
	public String rateUsers() {
		return "rateUsers";
	}
	
	
	
	@GetMapping("/timeUsers")
	public String timeUsers() throws InterruptedException {
		
		Thread.sleep(1000);
		
		return "timeUsers";
	}
	
	static int count =0;
	
	@GetMapping("/retryUsers")
	public String retryUsers() {
		count++;
		if(count%5!=0) {
			
			System.out.println("Retry users from exception");
			throw new RuntimeException("failed");
		}
		
		return "retryUser";
	}

}
