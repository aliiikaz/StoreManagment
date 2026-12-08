package com.storesystem.view;

import com.storesystem.config.Constants;
import com.storesystem.controller.OrderController;
import com.storesystem.repository.OrderRepository;
import com.storesystem.service.ReportService; // 🌟 اضافه شد: امپورت سرویس گزارشات مالی
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle(Constants.APP_TITLE != null ? Constants.APP_TITLE : "سیستم جامع مدیریت فروشگاه");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 750);
        setLocationRelativeTo(null);

        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);
        tabs.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        tabs.setFont(new Font("Tahoma", Font.BOLD, 13));

        // تب ۱: بخش مدیریت دسته‌بندی‌ها
        CategoryPanel categoryPanel = new CategoryPanel();
        tabs.addTab("مدیریت دسته‌بندی‌ها", categoryPanel);

        // تب ۲: بخش مدیریت کالاهای انبار
        ProductPanel productPanel = new ProductPanel();
        tabs.addTab("مدیریت کالاها (انبار)", productPanel);

        // تب ۳: بخش مشتریان
        CustomerPanel customerPanel = new CustomerPanel();
        tabs.addTab("مدیریت مشتریان", customerPanel);

        // تب ۴: سبد خرید آنی و تسویه حساب فاکتور
        OrderPanel orderPanel = new OrderPanel();
        new OrderController(orderPanel);
        tabs.addTab("صدور فاکتور (سبد خرید)", orderPanel);

        // تب ۵: سوابق کلیه فاکتورهای فروخته شده
        OrderHistoryPanel historyPanel = new OrderHistoryPanel();
        OrderRepository orderRepository = new OrderRepository();

        historyPanel.displayOrders(orderRepository.findAll());

        historyPanel.getRefreshBtn().addActionListener(e -> {
            historyPanel.displayOrders(orderRepository.findAll());
        });

        historyPanel.getDeleteBtn().addActionListener(e -> {
            String selectedId = historyPanel.getSelectedOrderId();
            if (selectedId == null) {
                historyPanel.showError("لطفاً یک فاکتور را از جدول جهت حذف انتخاب کنید.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(historyPanel, "آیا از حذف فاکتور " + selectedId + " مطمئن هستید؟", "تایید حذف", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                orderRepository.deleteById(selectedId);
                historyPanel.displayOrders(orderRepository.findAll());
                historyPanel.showMessage("فاکتور با موفقیت حذف شد.");
            }
        });
        tabs.addTab("سوابق فروش و فاکتورها", historyPanel);

        // تب ۶: داشبورد گزارشات مالی و نمودار خلاصه فروش
        ReportPanel reportPanel = new ReportPanel();

        // 🌟 کلید حل معما: اتصال کدهای بیزینس لایه سرویس گزارشات به کارت‌های گرافیکی صفحه
        ReportService reportService = new ReportService();

        // متد کمکی داخلی برای لود و رفرش آمارهای مالی
        Runnable refreshFinanceDashboard = () -> {
            reportPanel.setTotalRevenue(reportService.calculateTotalRevenue());
            reportPanel.setOrderCount(reportService.getTotalOrderCount());
            reportPanel.setAverageOrderValue(reportService.getAverageOrderValue());
        };

        // بارگذاری اولیه آمارها به محض بالا آمدن نرم‌افزار
        refreshFinanceDashboard.run();

        // اتصال دکمه «🔄 به‌روزرسانی آمار و نمودارها» به لایه دیتا برای محاسبه آنی فروش‌های جدید
        reportPanel.getRefreshBtn().addActionListener(e -> {
            refreshFinanceDashboard.run();
            JOptionPane.showMessageDialog(reportPanel, "📊 آمارهای مالی و داشبورد عملکرد با موفقیت به‌روزرسانی شد.", "سیستم گزارشات", JOptionPane.INFORMATION_MESSAGE);
        });

        tabs.addTab("گزارشات و آمارهای مالی", reportPanel);

        add(tabs);
    }
}