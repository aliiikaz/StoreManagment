package com.storesystem.controller;

import com.storesystem.model.Customer;
import com.storesystem.model.Order;
import com.storesystem.model.OrderItem;
import com.storesystem.model.Product;
import com.storesystem.repository.CustomerRepository;
import com.storesystem.repository.ProductRepository;
import com.storesystem.service.OrderService;
import com.storesystem.view.OrderPanel;
import com.storesystem.view.CustomerDialog;

import javax.swing.*;
import java.util.List;

public class OrderController {

    private final OrderPanel view;
    private final OrderService orderService = new OrderService();
    private final ProductRepository productRepository = new ProductRepository();
    private final CustomerRepository customerRepository = new CustomerRepository();

    public OrderController(OrderPanel view) {
        this.view = view;

        // اتصال اکشن‌های دکمه‌ها
        view.getSelectCustomerBtn().addActionListener(e -> handleSelectCustomer());
        view.getAddToCartBtn().addActionListener(e -> handleAddToCart());
        view.getRemoveBtn().addActionListener(e -> handleRemoveFromCart());
        view.getClearBtn().addActionListener(e -> handleClearCart());
        view.getCheckoutBtn().addActionListener(e -> handleCheckout());
        view.getRefreshBtn().addActionListener(e -> loadProducts());

        loadProducts();
    }

    private void loadProducts() {
        try {
            // بارگذاری محصولات از فایل واقعی products.json و نمایش در جدول انبار سمت چپ
            List<Product> products = productRepository.findAll();
            view.updateProductsList(products);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleSelectCustomer() {
        String name = JOptionPane.showInputDialog(null, "نام یا فامیل مشتری را وارد کنید:", "جستجوی مشتری", JOptionPane.QUESTION_MESSAGE);

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        List<Customer> customers = customerRepository.findByName(name.trim());

        if (customers == null || customers.isEmpty()) {
            view.showError("مشتری با این نام پیدا نشد!");
            return;
        }

        Customer selected;
        if (customers.size() == 1) {
            selected = customers.get(0);
        } else {
            String[] options = new String[customers.size()];
            for (int i = 0; i < customers.size(); i++) {
                options[i] = customers.get(i).getFirstName() + " " + customers.get(i).getLastName() + " - " + customers.get(i).getMobile();
            }

            int choice = JOptionPane.showOptionDialog(null,
                    "کدام مشتری مد نظر شماست؟",
                    "انتخاب مشتری",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choice < 0) return;
            selected = customers.get(choice);
        }

        view.setSelectedCustomer(selected);
    }

    private void handleAddToCart() {
        Product product = view.getSelectedProduct();
        if (product == null) {
            view.showError("لطفاً ابتدا یک کالا را از جدول سمت چپ انتخاب کنید!");
            return;
        }

        int quantity = view.getQuantity();
        if (product.getStock() < quantity) {
            view.showError("موجودی کالا در انبار کافی نیست! موجودی فعلی: " + product.getStock());
            return;
        }

        Order currentOrder = view.getCurrentOrder();
        boolean exists = false;

        for (OrderItem item : currentOrder.getItems()) {
            if (item.getProductCode() == product.getCode()) {
                if (product.getStock() < (item.getQuantity() + quantity)) {
                    view.showError("مجموع تعداد در سبد از موجودی انبار بیشتر می‌شود!");
                    return;
                }
                item.setQuantity(item.getQuantity() + quantity);
                item.setTotalPrice(item.getUnitPrice() * item.getQuantity());
                exists = true;

                break;
            }
        }

        if (!exists) {
            OrderItem newItem = new OrderItem();
            newItem.setProductCode(product.getCode());
            newItem.setProductName(product.getName());
            newItem.setQuantity(quantity);
            newItem.setUnitPrice(product.getPrice());
            newItem.setTotalPrice(product.getPrice() * quantity);
            currentOrder.getItems().add(newItem);
        }

        view.refreshCartTable();
    }

    private void handleRemoveFromCart() {
        int selectedRow = view.getSelectedCartRow();
        if (selectedRow < 0) {
            view.showError("لطفاً سطر مورد نظر را از جدول سبد خرید (سمت راست) انتخاب کنید.");
            return;
        }
        view.removeSelectedRow();
    }

    private void handleClearCart() {
        int confirm = JOptionPane.showConfirmDialog(view, "آیا مطمئن هستید که می‌خواهید سبد خرید فاکتور کاملاً خالی شود؟", "تایید عملیات", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (view.getCurrentOrder() != null) {
                view.getCurrentOrder().getItems().clear();
                view.refreshCartTable();
            }
        }
    }

    private void handleCheckout() {
        Order order = view.getCurrentOrder();
        Customer customer = view.getSelectedCustomer();

        if (customer == null) {
            view.showError("لطفاً ابتدا یک مشتری برای فاکتور انتخاب کنید (یا کاربر مهمان).");
            return;
        }

        if (order == null || order.getItems().isEmpty()) {
            view.showError("سبد خرید شما خالی است! امکان ثبت فاکتور خالی وجود ندارد.");
            return;
        }

        // تنظیم شناسه مشتری روی فاکتور
        order.setCustomerId(customer.getId());

        if (orderService.checkoutOrder(order, customer)) {
            view.showMessage("✓ فاکتور فروش با موفقیت ثبت شد!\nفایل متنی فاکتور صادر گردید.");
            order.getItems().clear();
            view.refreshCartTable();
            loadProducts(); // رفرش موجودی جدید انبار پس از فروش
        } else {
            view.showError("خطا در ثبت نهایی فاکتور سیستم.");
        }
    }
}