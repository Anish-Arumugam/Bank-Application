package com.example.BankApplication.Service;

import java.util.List;

import com.example.BankApplication.Entity.Account;

public interface AccountServices {
	public Account createAccount(Account account);
	public Account getAccountDetailsByAcctNumber(Long accountNumber);
	public List<Account> getAllAccountDetails();
	public Account depositAmount(Long accountNumber,Double amount);
	public Account withdrawAmount(Long accountNumber,Double amount);
	public void closeAccount(Long accountNumber);
}
