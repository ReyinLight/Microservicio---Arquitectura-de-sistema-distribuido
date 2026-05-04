package com.luis.payment.payment;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

@Validated
public record Customer(
        String id,
        @NotNull(message = "Fist name is requided")
        String firstName,
        @NotNull(message = "Last name is requided")
        String lastName,
        @NotNull(message = "Email is requided")
        @Email(message = "The customer is not correctly formatted")
        String email
) {
}
