package com.example.paymentservice.controller;

import com.example.paymentservice.client.CustomerClient;
import com.example.paymentservice.dto.CustomerResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final CustomerClient customerClient;

    public PaymentController(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    @GetMapping("/validate/{customerId}")
    public ResponseEntity<String> validateCustomer(@PathVariable String customerId) {
        CustomerResponse customer = customerClient.getCustomer(customerId);

        if ("ACTIVE".equals(customer.getStatus())) {
            return ResponseEntity.ok("Customer " + customerId + " is eligible for payment");
        } else {
            return ResponseEntity.ok("Customer " + customerId + " is not eligible for payment");
        }
    }
}
