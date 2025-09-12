package com.banking.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.banking.project.entity.Account;
import com.banking.project.repository.TransactionRepository;
import org.springframework.transaction.annotation.Transactional;
import com.banking.project.entity.TransactionDetail;
import com.banking.project.repository.AccountRepository;
import java.math.BigDecimal;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;
	@Autowired
	private AccountRepository accountRepository;

	public String processTransaction() {
		return transactionRepository.count() + " transactions processed";
	}

	@Transactional
	public String postCreditOnAccount(TransactionDetail transactionDetail) {
		// Implement the logic to credit amount to the account
		String fromAccountId = transactionDetail.getFromAccountId();
		BigDecimal amount = transactionDetail.getAmount();
		String toAccountId = transactionDetail.getToAccountId();
		
		try{
			
			Account fromAccount  = accountRepository.findById(Long.parseLong(fromAccountId))
				.orElseThrow(() -> new RuntimeException("From Account not found"));
			Account toAccount  = accountRepository.findById(Long.parseLong(toAccountId))
				.orElseThrow(() -> new RuntimeException("To Account not found"));
			if(fromAccount.getBalance().compareTo(amount)<0){
				return "Insufficient Balance";
			}
			fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
			toAccount.setBalance(toAccount.getBalance().add(amount));
			accountRepository.save(fromAccount);
			accountRepository.save(toAccount);
		}
		catch(Exception e){
			
			return "Transaction Failed";
		}

		// For example, find the account by ID, update the balance, and save it back
		return "Amount credited successfully";
	}
}
