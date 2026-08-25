package com.example.customerservice.controller;

import com.example.customerservice.dto.CustomerResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable String customerId) {
        // Hardcoded customer C101 as per the requirement
        if ("C101".equals(customerId)) {
            CustomerResponse customer = new CustomerResponse("C101", "Rahul", "ACTIVE");
            return ResponseEntity.ok(customer);
        }
        return ResponseEntity.notFound().build();
    }
}
