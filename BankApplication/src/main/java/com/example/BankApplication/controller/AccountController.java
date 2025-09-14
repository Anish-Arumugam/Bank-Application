package com.example.BankApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BankApplication.Entity.Account;
import com.example.BankApplication.Service.AccountServices;

@RestController
@RequestMapping("/account")
public class AccountController {
	@Autowired
	AccountServices service;
	
	@PostMapping("/create")
	public ResponseEntity<Account> createAccount(@RequestBody Account account){
		Account createAccount = service.createAccount(account);
		return ResponseEntity.status(HttpStatus.CREATED).body(createAccount);
	}
	@GetMapping("/{accountNumber}")
	public Account getAccountDetailsByAcctNumber(@PathVariable Long accountNumber) {
		Account account = service.getAccountDetailsByAcctNumber(accountNumber);
		return account;
	}
	@GetMapping("/allaccounts")
	public List<Account> getAllAccountDetails(){
		List<Account> ListOfAcct = service.getAllAccountDetails();
		return ListOfAcct;
	}
	@PutMapping("/deposit/{accountNumber}/{amount}")
	public Account depositAmount(@PathVariable Long accountNumber,@PathVariable Double amount) {
		Account account = service.depositAmount(accountNumber, amount);
		return account;
	}
	@PutMapping("/withdraw/{accountNumber}/{amount}")
	public Account withdrawAmount(@PathVariable Long accountNumber,@PathVariable Double amount) {
		Account account = service.withdrawAmount(accountNumber, amount);
		return account;
	}
	@DeleteMapping("/delete/{accountNumber}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long accountNumber) {
		service.closeAccount(accountNumber);
		return ResponseEntity.ok("Account closed");
	}
}
