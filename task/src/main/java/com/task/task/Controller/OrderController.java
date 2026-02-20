package com.task.task.Controller;

import com.task.task.Model.Order;
import com.task.task.Model.OrderRequest;
import com.task.task.Service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@Validated
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // ✅ Create Order
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> createOrder(@Valid @RequestBody OrderRequest request) {
        Order order = service.createOrder(request);
        return Map.of(
                "orderId", order.getOrderId(),
                "status", "CREATED"
        );
    }

    // ✅ Get Order by ID (only one method)
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable String orderId) {
        Order order = service.getOrder(orderId);
        return ResponseEntity.ok(order);
    }

    // ✅ Get Orders by Customer
    @GetMapping
    public List<Order> getOrdersByCustomer(@RequestParam String customerId) {
        return service.getOrdersByCustomer(customerId);
    }
}
