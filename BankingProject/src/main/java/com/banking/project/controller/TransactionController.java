package com.banking.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {


	@GetMapping("/hello")
	public String hello() {
		return "Hello from TransactionController";
	}
}
