package com.example.accountservice.service;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.accountservice.dto.CustomerDetailsResponse;

public interface ICustomerService {
	
	
	public CustomerDetailsResponse fetchCustomerdetials(@RequestParam Long id);

	
}
