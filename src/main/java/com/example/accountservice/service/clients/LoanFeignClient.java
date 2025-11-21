package com.example.accountservice.service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.accountservicel.loan.Loan;

@FeignClient("LOAN")
public interface LoanFeignClient {

	//@GetMapping("api/fetch")
	  @GetMapping("/api/loans/{id}")
	public ResponseEntity<Loan> getById(@PathVariable Long id);

}
