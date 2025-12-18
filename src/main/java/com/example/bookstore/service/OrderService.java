package com.example.bookstore.service;

import com.example.bookstore.dto.CreateOrderRequest;
import com.example.bookstore.entity.Order;
import com.example.bookstore.entity.OrderStatus;

import java.util.List;

public interface OrderService {

    Order placeOrder(CreateOrderRequest request);

    List<Order> getMyOrders();

    List<Order> getAllOrders();

    void updateStatus(Long orderId, OrderStatus status);
}
