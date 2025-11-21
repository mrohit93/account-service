package com.example.accountservice.service.clients;

import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.accountservice.card.Card;



@RestController
@FeignClient("CARDS")
@LoadBalancerClient("CARD")
public interface CardFeignClient {

	// @GetMapping("api/fetch")
	// @GetMapping("/api/card/{id}")
	@GetMapping("/api/cards/{id}")
	public ResponseEntity<Card> getById(@PathVariable Long id);

}
