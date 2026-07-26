package com.company.loan.dto;

import java.math.BigDecimal;

public record LoanRequest(
        // i have changed Long to String, because in customer-service id is String ,because we are using MongoDb in Customer-service
        String customerId,
        String loanType,
        BigDecimal totalAmount
) {}