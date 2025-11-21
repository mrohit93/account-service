package com.example.accountservice.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.accountservice.card.Card;
import com.example.accountservice.dto.CustomerDetailsResponse;
import com.example.accountservice.entity.Account;
import com.example.accountservice.repository.AccountRepository;
import com.example.accountservice.service.AccountService;
import com.example.accountservice.service.ICustomerService;
import com.example.accountservice.service.clients.CardFeignClient;
import com.example.accountservice.service.clients.LoanFeignClient;
import com.example.accountservicel.loan.Loan;
import com.netflix.discovery.converters.Auto;

@Service
public class CustomerServiceImpl implements ICustomerService {

	
	
	@Autowired
	private AccountService service;
	@Autowired
	private AccountRepository accountrepository;
	@Autowired
	private CardFeignClient carfeignClient;

	@Autowired
	private LoanFeignClient loanfeignClient;

	@Override
	public CustomerDetailsResponse fetchCustomerdetials(Long id) {

		//ResponseEntity<Account> account = service.getAccountById(id).map(ResponseEntity::ok)
			//	.orElse(ResponseEntity.notFound().build());

		
		Account acc = service.getAccountById(id)
	            .orElseThrow(() -> new RuntimeException("Account not found"));

		
	//	ResponseEntity<Card> cardaccount  =	carfeignClient.getById(id);	
		
		 Card card = carfeignClient.getById(id).getBody();
		
		
		//System.out.println("Card Service Caloing   "+cardaccount.toString());
		ResponseEntity<Loan> loanccount=loanfeignClient.getById(id);
		
		
		
		
		CustomerDetailsResponse response = new CustomerDetailsResponse();
		
		
		
		System.out.println("account :"+acc);
		//System.out.println("cardaccount :"+cardaccount);
		System.out.println("loanccount :"+loanccount);
		response.setAccount(acc);
	    response.setCard(card);
	    response.setLoan(loanccount);  // ✔ corrected
	    ///response.setLoan(loanccount);
	    
	    return response;
		
		
	}

}
