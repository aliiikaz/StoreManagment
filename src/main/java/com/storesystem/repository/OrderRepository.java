package com.storesystem.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.storesystem.config.Constants;
import com.storesystem.model.Order;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderRepository {

    private ObjectMapper mapper = new ObjectMapper();
    private String filePath = Constants.ORDERS_FILE;

    // بارگذاری
    public List<Order> loadAll() {
        try {
            File file = new File(filePath);
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }
            return mapper.readValue(file, new TypeReference<List<Order>>() {});
        } catch (Exception e) {
            System.err.println("خطا: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ذخیره
    public void saveAll(List<Order> orders) {
        try {
            new File(filePath).getParentFile().mkdirs();
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), orders);
        } catch (Exception e) {
            System.err.println("خطا: " + e.getMessage());
        }
    }

    // افزودن
    public void add(Order order) {
        List<Order> orders = loadAll();

        // پیدا کردن بزرگترین شماره
        int maxNum = 0;
        for (Order o : orders) {
            String num = o.getId().replace(Constants.INVOICE_PREFIX, "");
            try {
                int n = Integer.parseInt(num);
                if (n > maxNum) {
                    maxNum = n;
                }
            } catch (Exception e) {
                // ignore
            }
        }

        String newId = Constants.INVOICE_PREFIX + String.format("%05d", maxNum + 1);
        order.setId(newId);
        orders.add(order);
        saveAll(orders);
        System.out.println("✓ سفارش اضافه شد: " + newId);
    }

    // دریافت تمام
    public List<Order> findAll() {
        return loadAll();
    }

    // پیدا کردن با ID
    public Optional<Order> findById(String id) {
        List<Order> orders = loadAll();
        for (Order o : orders) {
            if (o.getId().equals(id)) {
                return Optional.of(o);
            }
        }
        return Optional.empty();
    }

    // سفارش‌های یک مشتری
    public List<Order> findByCustomerId(int customerId) {
        List<Order> result = new ArrayList<>();
        List<Order> orders = loadAll();

        for (Order o : orders) {
            if (o.getCustomerId().equals(customerId) ) {
                result.add(o);
            }
        }
        return result;
    }

    // حذف
    public void deleteById(String id) {
        List<Order> orders = loadAll();

        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(id)) {
                orders.remove(i);
                saveAll(orders);
                System.out.println("✓ سفارش حذف شد");
                return;
            }
        }
        System.out.println("✗ سفارش پیدا نشد");
    }

    // محاسبه درآمد کل
    public long calculateTotalRevenue() {
        long total = 0;
        List<Order> orders = loadAll();

        for (Order o : orders) {
            total += o.getTotalAmount();
        }
        return total;
    }

    // میانگین ارزش سفارش
    public long calculateAverageOrderValue() {
        List<Order> orders = loadAll();

        if (orders.isEmpty()) {
            return 0;
        }

        long total = calculateTotalRevenue();
        return total / orders.size();
    }
}