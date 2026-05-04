package com.luis.order.order;

import com.luis.order.customer.CustomerClient;
import com.luis.order.exception.BusinessException;
import com.luis.order.kafka.OrderConfirmation;
import com.luis.order.kafka.OrderProducer;
import com.luis.order.orderline.OrderLineRequest;
import com.luis.order.orderline.OrderLineService;
import com.luis.order.payment.PaymentClient;
import com.luis.order.payment.PaymentRequest;
import com.luis.order.product.ProductClient;
import com.luis.order.product.ProductFeignClient;
import com.luis.order.product.PurchaseRequest;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class OrderService {

    private final OrderRepository repository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;
    private final PaymentClient paymentClient;

    private final ProductFeignClient productFeignClient;

    public Integer createOrder(@Valid OrderRequest request) {

        // Check the customer --> OpenFeign
        var customer = this.customerClient.findCustomerById(request.customerId())
                .orElseThrow(() -> new BusinessException("Cannot create order:: No Customer exists with the provided ID: " + request.customerId()));

        // Purchase the products --> product-ms (RestTemplate)
//        System.out.println("\n\n*********Products list from request: " + request.products().get(0) + "\n\n");
        var purchasedProducts = this.productClient.purchaseProducts(request.products());
//        var purchasedProducts = productFeignClient.purchaseProducts(request.products());


        //persist order
        var order = this.repository.save(mapper.toOrder(request));

        // persist order lines
        for (PurchaseRequest purchaseRequest : request.products()){
            orderLineService.saveOrderLine(
                    new OrderLineRequest(
                            null,
                            order.getId(),
                            purchaseRequest.productId(),
                            purchaseRequest.quantity()
                    )
            );
        }

        // todo start payment process
        var paymentRequest = new PaymentRequest(
                request.amount(),
                request.paymentMethod(),
                order.getId(),
                order.getReference(),
                customer
        );

        paymentClient.requestOrderPayment(paymentRequest);

        // send the order confirmation --> notification-ms (kafka)
        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(),
                        request.amount(),
                        request.paymentMethod(),
                        customer,
                        purchasedProducts
                )
        );

        return order.getId();
    }

    public List<OrderResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::fromOrder)
                .collect(Collectors.toList());
    }

    public OrderResponse findById(Integer orderId) {
        return repository.findById(orderId)
                .map(mapper::fromOrder)
                .orElseThrow(() -> new EntityNotFoundException(String.format("No order found with the provided ID: %d", orderId)));
    }
}
