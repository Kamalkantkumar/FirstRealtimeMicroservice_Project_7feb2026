package com.company.customer.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.company.customer.entity.Customer;

@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {

	// Spring Data MongoDB reads this method name and automatically writes the NoSQL query for you.
	// It checks if a document exists matching either the email OR the national ID.
	boolean existsByEmailOrNationalIdentityNumber(String email, String nationalIdentityNumber);

}