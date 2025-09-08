package com.banking.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banking.project.entity.Reconciliation;

@Repository
public interface ReconciliationRepository extends JpaRepository<Reconciliation, Long> {
	// Custom query methods (if any) go here
}
