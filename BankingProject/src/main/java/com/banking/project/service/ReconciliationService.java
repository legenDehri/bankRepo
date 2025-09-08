package com.banking.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.project.repository.ReconciliationRepository;
@Service
public class ReconciliationService {

    @Autowired
    private ReconciliationRepository reconciliationRepository;

	public String reconcile() {
		return reconciliationRepository.count() + " transactions reconciled";  
	}
}
