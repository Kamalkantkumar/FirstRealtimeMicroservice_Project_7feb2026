package com.company.customer.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.company.customer.dto.LoanResponse;

@FeignClient(name= "loan-service")
public interface LoanClient {

	// 👇 CHANGED: Long customerId is now String customerId to match MongoDB ObjectId
	// Also explicitly named the @PathVariable("customerId") which is a best practice for Feign
	@GetMapping("/api/loans/customer/{customerId}")
	public List<LoanResponse> getLoans(@PathVariable("customerId") String customerId);

}