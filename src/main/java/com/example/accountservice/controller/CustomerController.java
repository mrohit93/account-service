package com.example.accountservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.accountservice.dto.CustomerDetailsResponse;
import com.example.accountservice.service.ICustomerService;

@RestController
@RequestMapping("api")
public class CustomerController {

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    @Autowired
    private ICustomerService icustservice;

    @GetMapping("fetchcustomerDetials/{id}")
    public CustomerDetailsResponse fetchCustomerdetials(@PathVariable Long id) {

        log.info("Inside fetchcustomerDetials, customerId: {}", id);

        return icustservice.fetchCustomerdetials(id);
    }
}




//http://localhost:8080/api/fetchcustomerDetials/1