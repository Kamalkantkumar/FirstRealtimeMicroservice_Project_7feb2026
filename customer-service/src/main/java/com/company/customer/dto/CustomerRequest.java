package com.company.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
/* You made a brilliant architectural choice by using a Java record here. Because records are strictly immutable, you completely eliminate the risk of another developer accidentally modifying the customer's data mid-flight between the Controller and the Service layer.

However, I noticed you imported jakarta.validation.constraints.NotBlank, but you did not actually apply it to the fields!

Because we added the @Valid annotation to your Controller in the previous step, we must place the validation rules directly onto this DTO. Here is the fully secured version:*/
// Using a record guarantees the incoming data cannot be altered during processing.
public record CustomerRequest(

        @NotBlank(message = "First name is strongly required")
        String firstName,

        @NotBlank(message = "Last name is strongly required")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        @Pattern(regexp = "^[A-Za-z0-9+_.-]+@gmail\\.com$", message = "Email must be a @gmail.com address")
        String email,

        @NotBlank(message = "Phone number is required")
        String phoneNumber,

        @NotBlank(message = "National Identity Number is required")
        String nationalIdentityNumber // e.g., PAN, SSN, or Aadhar
) {}