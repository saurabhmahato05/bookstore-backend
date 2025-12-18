package com.example.bookstore.controller;

import com.example.bookstore.dto.CreateOrderRequest;
import com.example.bookstore.entity.Order;
import com.example.bookstore.entity.OrderStatus;
import com.example.bookstore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // CUSTOMER → place order
    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public Order placeOrder(@RequestBody CreateOrderRequest request) {
        return orderService.placeOrder(request);
    }

    // CUSTOMER → view own orders
    @GetMapping("/my")
    @PreAuthorize("hasRole('CUSTOMER')")
    public List<Order> myOrders() {
        return orderService.getMyOrders();
    }

    // ADMIN → view all orders
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Order> allOrders() {
        return orderService.getAllOrders();
    }

    // ADMIN → update order status
    @PutMapping("/admin/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public void updateStatus(@PathVariable Long id,
                             @RequestParam OrderStatus status) {
        orderService.updateStatus(id, status);
    }
}
