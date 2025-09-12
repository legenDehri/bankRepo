package com.banking.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.banking.project.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

	public List<String> getAccountDetails() {
		return accountRepository.findAll().stream()
			.map(account -> "Account No: " + account.getAccountNo() + ", Balance: " + account.getBalance())
			.toList();
	}

}
