package com.storesystem.service;

import com.storesystem.model.*;
import com.storesystem.repository.OrderRepository;
import com.storesystem.repository.ProductRepository;
import com.storesystem.util.InvoiceGenerator;
import com.storesystem.util.JalaliDateUtils;
import com.storesystem.util.ValidatorUtils;

import java.util.List;
import java.util.Optional;

public class OrderService {

    private OrderRepository orderRepository = new OrderRepository();
    private ProductRepository productRepository = new ProductRepository();
    private ProductService productService = new ProductService();

    // 🌟 اصلاح شد: تبدیل int customerId به String customerId
    public Order createOrder(String customerId) {
        Order order = new Order();
        order.setCustomerId(customerId);
        order.setOrderDate(JalaliDateUtils.getTodayJalali());
        return order;
    }

    public boolean addItemToOrder(Order order, int productCode, int quantity) {
        if (!ValidatorUtils.isValidQuantity(quantity)) {
            System.err.println("✗ تعداد نامعتبر");
            return false;
        }

        Optional<Product> product = productRepository.findByCode(productCode);
        if (product.isEmpty()) {
            System.err.println("✗ محصول پیدا نشد");
            return false;
        }

        if (product.get().getStock() < quantity) {
            System.err.println("✗ موجودی ناکافی!");
            return false;
        }

        OrderItem item = new OrderItem(
                product.get().getCode(),
                product.get().getName(),
                quantity,
                product.get().getPrice()
        );

        order.addItem(item);
        System.out.println("✓ محصول اضافه شد");
        return true;
    }

    public void removeItemFromOrder(Order order, int itemIndex) {
        if (itemIndex >= 0 && itemIndex < order.getItems().size()) {
            order.removeItem(order.getItems().get(itemIndex));
            System.out.println("✓ محصول حذف شد");
        }
    }

    public long calculateOrderTotal(Order order) {
        long total = 0;
        for (OrderItem item : order.getItems()) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public boolean checkoutOrder(Order order, Customer customer) {
        if (order.getItems().isEmpty()) {
            System.err.println("✗ سفارش خالی است");
            return false;
        }

        long total = calculateOrderTotal(order);
        if (total <= 0) {
            System.err.println("✗ جمع کل نامعتبر");
            return false;
        }

        order.setOrderDate(JalaliDateUtils.getTodayJalali());
        order.setTotalAmount(total);

        // ذخیره سفارش
        orderRepository.add(order);

        // کاهش موجودی انبار کالاها
        for (OrderItem item : order.getItems()) {
            productService.decreaseStock(item.getProductCode(), item.getQuantity());
        }

        // تولید خودکار فایل فاکتور متنی
        InvoiceGenerator.generateInvoice(order, customer);

        System.out.println("✓ سفارش ثبت شد: " + order.getId());
        return true;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(String id) {
        return orderRepository.findById(id);
    }

    public boolean deleteOrder(String id) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isEmpty()) {
            System.err.println("✗ سفارش پیدا نشد");
            return false;
        }
        orderRepository.deleteById(id);
        System.out.println("✓ سفارش حذف شد");
        return true;
    }
}