package com.task.task.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class OrderRequest {
    @NotBlank(message = "customerId must not be empty")
    private String customerId;

    @NotBlank(message = "product must not be empty")
    private String product;

    @Min(value = 1, message = "amount must be greater than 0")
    private double amount;

    public OrderRequest(String customerId, String product, double amount) {
        this.customerId = customerId;
        this.product = product;
        this.amount = amount;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
