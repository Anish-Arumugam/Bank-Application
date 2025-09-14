package com.example.BankApplication.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BankApplication.Entity.Account;
import com.example.BankApplication.repo.AccountRepository;
@Service
public class AccountServiceImpl implements AccountServices{
	@Autowired
	AccountRepository repo;
	@Override
	public Account createAccount(Account account) {
		// TODO Auto-generated method stub
			Account acctsaved = repo.save(account);
			return acctsaved;
		}

	@Override
	public Account getAccountDetailsByAcctNumber(Long accountNumber) {
		// TODO Auto-generated method stub
		Optional<Account> account = repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account is not present");
		}
		Account acct_found = account.get();
		return acct_found;
	}

	@Override
	public List<Account> getAllAccountDetails() {
		// TODO Auto-generated method stub
		List<Account> acct = repo.findAll();
		return acct;
	}

	@Override
	public Account depositAmount(Long accountNumber, Double amount) {
		// TODO Auto-generated method stub
		Optional<Account> account = repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account is not present");
		}
		Account acctPresent = account.get();
		Double totalBalance = acctPresent.getAccount_balance()+amount;
		acctPresent.setAccount_balance(totalBalance);
		repo.save(acctPresent);
		return acctPresent;
	}

	@Override
	public Account withdrawAmount(Long accountNumber, Double amount) {
		// TODO Auto-generated method stub
		Optional<Account> account = repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account is not present");
		}
		Account acctPresent = account.get();
		Double acctBalance = acctPresent.getAccount_balance()-amount;
		acctPresent.setAccount_balance(acctBalance);
		repo.save(acctPresent);
		return acctPresent;
	}

	@Override
	public void closeAccount(Long accountNumber) {
		// TODO Auto-generated method stub
		getAccountDetailsByAcctNumber(accountNumber);
		repo.deleteById(accountNumber);
	}
	
}
