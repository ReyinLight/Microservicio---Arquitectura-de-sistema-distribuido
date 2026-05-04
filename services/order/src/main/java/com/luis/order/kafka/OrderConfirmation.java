package com.luis.order.kafka;

import com.luis.order.customer.CustomerResponse;
import com.luis.order.order.PaymentMethod;
import com.luis.order.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customer,
        List<PurchaseResponse> products
) {
}
