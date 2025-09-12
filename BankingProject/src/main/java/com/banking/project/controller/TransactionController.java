package com.banking.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import com.banking.project.entity.TransactionDetail;
import com.banking.project.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

	@Autowired
	private TransactionService transactionService;

	@GetMapping("/hello")
	public String hello() {
		return "Hello from TransactionController";
	}

	@PostMapping("/credit")
	public String postCreditOnAccount(@RequestBody TransactionDetail transactionDetail) {
		return transactionService.postCreditOnAccount(transactionDetail);
	}
}
