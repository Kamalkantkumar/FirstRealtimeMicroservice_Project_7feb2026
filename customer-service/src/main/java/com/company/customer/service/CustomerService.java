package com.company.customer.service;

import com.company.customer.dto.CustomerDetailsResponse;
import com.company.customer.dto.CustomerRequest;
import com.company.customer.entity.Customer;

public interface CustomerService {

    // 1. Returns a String because MongoDB generates alphanumeric ObjectIds
    String addCustomerDetails(CustomerRequest request);

    // 2. Accepts a String ID to query the MongoDB repository
    Customer getById(String id);

    // 3. The Feign client contract must also be updated to accept the String ID
    CustomerDetailsResponse getCustomerDetails(String customerId);
}