package com.company.customer.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.customer.client.LoanClient;
import com.company.customer.dto.CustomerDetailsResponse;
import com.company.customer.dto.CustomerRequest;
import com.company.customer.dto.LoanResponse;
import com.company.customer.entity.Customer;
import com.company.customer.exception.CustomerAlreadyExistsException;
import com.company.customer.repository.CustomerRepository;
import com.company.customer.service.CustomerService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final LoanClient loanClient;

    // We check for duplicates first. We do not log PII (name, email) to prevent security breaches.
    @Override
    @Transactional // Note: MongoDB requires a Replica Set for @Transactional to work!
    public String addCustomerDetails(CustomerRequest request) { // Changed return type to String
        log.info("Processing new customer registration request.");

        // 1. Prevent duplicate accounts by checking the database first
        if (customerRepository.existsByEmailOrNationalIdentityNumber(request.email(), request.nationalIdentityNumber())) {
            log.warn("Registration failed: Customer with provided identity already exists.");
            throw new CustomerAlreadyExistsException("Registration Failed: A user already exists with the provided Email or National Identity Number.");
        }

        // 2. Build the entity (Removed manual createdAt injection, Mongo Auditing handles it)
        Customer newCustomer = Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .nationalIdentityNumber(request.nationalIdentityNumber())
                .build();

        // 3. Save to MongoDB
        Customer savedCustomer = customerRepository.save(newCustomer);

        log.info("Successfully created new customer. Assigned Customer ID: {}", savedCustomer.getId());

        return savedCustomer.getId(); // Returns the generated ObjectId string
    }

    @Override
    public Customer getById(String id) { // Changed parameter to String
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Customer Not Found for " + id + " id, Please Enter Correct Id"));
    }

    // 🔴 Circuit Breaker added here
    @Override
    @CircuitBreaker(name = "loanService", fallbackMethod = "loanServiceFallback")
    @Retry(name = "loanService")
    @RateLimiter(name = "loanService")
    public CustomerDetailsResponse getCustomerDetails(String customerId) { // Changed parameter to String

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Feign call (Ensure your LoanClient interface is also updated to accept a String!)
        List<LoanResponse> loans = loanClient.getLoans(customerId);

        return new CustomerDetailsResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getNationalIdentityNumber(),
                loans);
    }

    // 🟢 Fallback method
    public CustomerDetailsResponse loanServiceFallback(String customerId, Throwable ex) { // Signature MUST match primary method exactly

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        log.error("Loan Service is DOWN or failing. Activating fallback. Error: {}", ex.getMessage());

        return new CustomerDetailsResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getNationalIdentityNumber(),
                List.of() // Returns empty loans list to keep UI from crashing
        );
    }
}