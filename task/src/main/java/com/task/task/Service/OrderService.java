package com.task.task.Service;

import com.task.task.Model.Order;
import com.task.task.Model.OrderRequest;
import com.task.task.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    // ✅ Create Order
    public Order createOrder(OrderRequest request) {
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setCustomerId(request.getCustomerId());
        order.setProduct(request.getProduct());
        order.setAmount(request.getAmount());
        order.setCreatedAt(LocalDateTime.now());

        repository.save(order);
        return order;
    }

    // ✅ Get Order by ID
    public Order getOrder(String orderId) {
        return repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // ✅ Get Orders by Customer
    public List<Order> getOrdersByCustomer(String customerId) {
        return repository.findByCustomerId(customerId);
    }
}
