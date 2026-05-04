package com.luis.order.product;

import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(
        name = "product-service",
        url = "${application.config.product-url}"
)
public interface ProductFeignClient {
    @PostMapping("/purchase")
    List<PurchaseResponse> purchaseProducts(@RequestBody @Valid List<PurchaseRequest> requests);
}