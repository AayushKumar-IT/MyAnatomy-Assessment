package com.example.customerservice.dto;

public class CustomerResponse {

    private String customerId;
    private String name;
    private String status;

    public CustomerResponse() {}

    public CustomerResponse(String customerId, String name, String status) {
        this.customerId = customerId;
        this.name = name;
        this.status = status;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
