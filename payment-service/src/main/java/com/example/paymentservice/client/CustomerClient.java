package com.example.paymentservice.client;

import com.example.paymentservice.dto.CustomerResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * CustomerClient — uses Spring RestClient to call Customer Service.
 * Calls http://localhost:8081/api/customers/{customerId}
 */
@Component
public class CustomerClient {

    private final RestClient restClient;

    public CustomerClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public CustomerResponse getCustomer(String customerId) {
        return restClient.get()
                .uri("/api/customers/{customerId}", customerId)
                .retrieve()
                .body(CustomerResponse.class);
    }
}
