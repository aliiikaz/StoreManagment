package com.storesystem.view;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class ReportPanel extends JPanel {

    private JLabel totalRevenueLabel;
    private JLabel orderCountLabel;
    private JLabel averageOrderLabel;
    private JButton refreshBtn;

    public ReportPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // ۱. پنل بالایی حاوی کارت‌های داشبورد گرافیکی
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        summaryPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        summaryPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "خلاصه وضعیت عملکرد فروشگاه",
                TitledBorder.RIGHT, TitledBorder.TOP));

        // ایجاد ۳ کارت خلاصه آماری با رنگ‌های ملایم حسابداری
        JPanel revenuePanel = createDashboardCard("💰 کل درآمد حاصل از فروش", totalRevenueLabel = new JLabel("0 ریال"), new Color(240, 249, 241));
        JPanel countPanel = createDashboardCard("📦 تعداد کل فاکتورهای صادره", orderCountLabel = new JLabel("0"), new Color(241, 244, 249));
        JPanel avgPanel = createDashboardCard("📊 میانگین ارزش هر فاکتور", averageOrderLabel = new JLabel("0 ریال"), new Color(254, 249, 239));

        summaryPanel.add(revenuePanel);
        summaryPanel.add(countPanel);
        summaryPanel.add(avgPanel);

        add(summaryPanel, BorderLayout.NORTH);

        // مرکز پنل برای افزودن نمودارها یا جزئیات گزارش در آینده
        JPanel centerPlaceholder = new JPanel(new BorderLayout());
        centerPlaceholder.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        JLabel infoLabel = new JLabel("داشبورد تحلیل هوشمند سیستم مدیریت فروشگاه آماده به کار است.");
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoLabel.setForeground(Color.GRAY);
        centerPlaceholder.add(infoLabel, BorderLayout.CENTER);
        add(centerPlaceholder, BorderLayout.CENTER);

        // ۲. دکمه بروزرسانی نمودارها و آمارها در پایین
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        refreshBtn = new JButton("🔄 به‌روزرسانی آمار و نمودارها");
        refreshBtn.setPreferredSize(new Dimension(200, 32));
        btnPanel.add(refreshBtn);

        add(btnPanel, BorderLayout.SOUTH);
    }

    private JPanel createDashboardCard(String title, JLabel valueLabel, Color bgColor) {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 220), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panel.setBackground(bgColor);
        panel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        titleLabel.setForeground(new Color(80, 90, 100));
        titleLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        valueLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        valueLabel.setForeground(new Color(40, 50, 60));
        valueLabel.setHorizontalAlignment(SwingConstants.LEFT); // نمایش ارقام مالی به صورت چپ‌چین

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);
        return panel;
    }

    public void setTotalRevenue(long revenue) {
        totalRevenueLabel.setText(String.format("%,d", revenue) + " ریال");
    }

    public void setOrderCount(int count) {
        orderCountLabel.setText(String.valueOf(count));
    }

    public void setAverageOrderValue(long avgValue) {
        averageOrderLabel.setText(String.format("%,d", avgValue) + " ریال");
    }

    public JButton getRefreshBtn() { return refreshBtn; }
}