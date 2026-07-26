package com.company.customer.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "customers") // 1. Replaces @Entity and @Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    private String id; // 2. Changed from Long to String (MongoDB standard ObjectId)

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Indexed(unique = true) // 3. Enforces unique constraint in MongoDB index
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@gmail\\.com$", message = "Email must be a @gmail.com address")
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @Indexed(unique = true) // 4. Enforces unique National Identity Number index
    @NotBlank(message = "National Identity Number is required")
    private String nationalIdentityNumber;

    @CreatedDate // 5. Automatically set by Spring Data Mongo Auditing
    private LocalDateTime createdAt;

    @LastModifiedDate // Tracks updates automatically
    private LocalDateTime updatedAt;

    @Version // 6. Enterprise concurrency control (Optimistic Locking)
    private Long version;
}