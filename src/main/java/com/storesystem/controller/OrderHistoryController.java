package com.storesystem.controller;

import com.storesystem.model.Order;
import com.storesystem.service.OrderService;
import com.storesystem.view.OrderHistoryPanel;

import javax.swing.*;
import java.util.List;

public class OrderHistoryController {

    private OrderHistoryPanel view;
    private OrderService service = new OrderService();

    public OrderHistoryController(OrderHistoryPanel view) {
        this.view = view;

        view.getDeleteBtn().addActionListener(e -> handleDelete());
        view.getRefreshBtn().addActionListener(e -> loadOrders());

        loadOrders();
    }

    private void loadOrders() {
        List<Order> orders = service.getAllOrders();
        view.displayOrders(orders);
    }

    private void handleDelete() {
        // اصلاح شد: تغییر نوع داده به int بر اساس خروجی پنل
        String orderId = view.getSelectedOrderId();

        // در Swing اگر سطری انتخاب نشود، متد getSelectedRow مقدار -1 برمی‌گرداند
        if (orderId.equals(-1) ) {
            view.showError("لطفاً ابتدا یک سفارش را از جدول انتخاب کنید!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "آیا از حذف این سفارش مطمئن هستید؟",
                "تایید حذف",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            // نکته: اگر متد deleteOrder در OrderService ورودی رشته می‌گیرد،
            // باید آن را به صورت String.valueOf(orderId) پاس دهید.
            if (service.deleteOrder(String.valueOf(orderId))) {
                view.showMessage("سفارش با موفقیت حذف شد!");
                loadOrders();
            } else {
                view.showError("خطا در حذف سفارش!");
            }
        }
    }
}