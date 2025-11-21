
package com.example.accountservice.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.accountservice.dto.AccountsContactInfo;
import com.example.accountservice.entity.Account;
import com.example.accountservice.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
@EnableFeignClients
@EnableDiscoveryClient
public class AccountController {

	
	
	 private static final Logger log = LoggerFactory.getLogger(AccountController.class);
	@Autowired
	private AccountService service;

	@Autowired
	private Environment env;

	@Autowired
	private AccountsContactInfo accountcontactinfo;

	@Value("${build.version}")
	private String buildVersion;

	@GetMapping("contact-info")
	public AccountsContactInfo getContactInfo() {
		
		System.out.println(accountcontactinfo.getContactDetails());
		return accountcontactinfo;
	}

	@GetMapping("/java-version")
	public String getVersion() {
		System.out.println("Inside getJava verion method" + env.getProperty("java.home"));
		System.out.println("Default profile " + System.getenv("JAVA_HOME"));
		System.out.println(System.getProperty("java.home"));
		return env.getProperty("java.home");
	}

	@GetMapping("/build-info")
	public String getBUildVersion() {
		return buildVersion;
	}

	@PostMapping("/create")
	public ResponseEntity<Account> create(@RequestBody Account account) {
		log.info("inside create Account ");
		System.out.println("Inside Account create Method");
		Account created = service.createAccount(account);
		return ResponseEntity.ok(created);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Account> getById(@PathVariable Long id) {
		log.info("Get By id");
		return service.getAccountById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@GetMapping
	public ResponseEntity<List<Account>> getAll() {
		return ResponseEntity.ok(service.getAllAccounts());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Account> update(@PathVariable Long id, @RequestBody Account account) {
		try {
			Account updated = service.updateAccount(id, account);
			return ResponseEntity.ok(updated);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.deleteAccount(id);
		return ResponseEntity.noContent().build();
	}

}
