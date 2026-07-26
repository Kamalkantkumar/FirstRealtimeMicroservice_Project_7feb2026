package com.company.customer.dto;

import java.util.List;

/*This is the exact update required for your CustomerDetailsResponse record. You must change the id field from Long to String so it can properly hold the MongoDB ObjectId without crashing.*/

public record CustomerDetailsResponse(
        String id, // 1. CHANGED: Must be String to hold the MongoDB ObjectId
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String nationalIdentityNumber,
        List<LoanResponse> loans
) {}