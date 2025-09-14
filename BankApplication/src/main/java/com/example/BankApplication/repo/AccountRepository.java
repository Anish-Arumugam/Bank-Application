package com.example.BankApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BankApplication.Entity.Account;

public interface AccountRepository extends JpaRepository<Account,Long>{

}
