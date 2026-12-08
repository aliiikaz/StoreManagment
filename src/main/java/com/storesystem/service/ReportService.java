package com.storesystem.service;

import com.storesystem.repository.OrderRepository;
import com.storesystem.model.Order;

import java.util.List;

public class ReportService {

    private OrderRepository orderRepository = new OrderRepository();

    // درآمد کل
    public long calculateTotalRevenue() {
        return orderRepository.calculateTotalRevenue();
    }

    // تعداد کل سفارش‌ها
    public int getTotalOrderCount() {
        List<Order> orders = orderRepository.findAll();
        return orders.size();
    }

    // میانگین ارزش سفارش
    public long getAverageOrderValue() {
        List<Order> orders = orderRepository.findAll();

        if (orders.isEmpty()) {
            return 0;
        }

        long total = calculateTotalRevenue();
        return total / orders.size();
    }
}