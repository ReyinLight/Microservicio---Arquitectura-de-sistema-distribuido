package com.luis.notification.kafka.order;

import com.luis.notification.kafka.payment.PaymentMethod;
import org.springframework.data.geo.CustomMetric;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        Customer customer,
        List<Product> products

) {
}
