package com.luis.customer.customer;

import jakarta.validation.constraints.NotNull;

public record CustomerResponse(
        String id,
        String firstName,
        String lastname,
        String email,
        Address address
) {
}
