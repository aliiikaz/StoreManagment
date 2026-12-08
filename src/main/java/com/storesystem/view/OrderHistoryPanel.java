package com.storesystem.view;

import com.storesystem.model.Order;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class OrderHistoryPanel extends JPanel {

    private JTable orderTable;
    private DefaultTableModel model;
    private JTextField fromDateFields;
    private JTextField toDateFields;
    private JButton filterBtn;
    private JButton deleteBtn;
    private JButton deleteAllBtn;
    private JButton refreshBtn;

    public OrderHistoryPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // ۱. پنل فیلتر پیشرفته تاریخ شمسی
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        filterPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        filterPanel.setBorder(BorderFactory.createTitledBorder("فیلتر فاکتورها بر اساس تاریخ جلالی"));

        JLabel fromLabel = new JLabel("از تاریخ:");
        fromDateFields = new JTextField("1405/01/01", 10);
        fromDateFields.setHorizontalAlignment(JTextField.CENTER);

        JLabel toLabel = new JLabel("تا تاریخ:");
        toDateFields = new JTextField("1405/03/31", 10);
        toDateFields.setHorizontalAlignment(JTextField.CENTER);

        filterBtn = new JButton("اعمال فیلتر زمان");

        filterPanel.add(fromLabel);
        filterPanel.add(fromDateFields);
        filterPanel.add(toLabel);
        filterPanel.add(toDateFields);
        filterPanel.add(filterBtn);
        add(filterPanel, BorderLayout.NORTH);

        // ۲. جدول سوابق فاکتورها
        String[] cols = {"شماره سفارش", "شناسه مشتری", "تاریخ ثبت فاکتور", "مبلغ کل فاکتور (ریال)"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        orderTable = new JTable(model);
        orderTable.setRowHeight(30);
        orderTable.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        for (int i = 0; i < orderTable.getColumnCount(); i++) {
            orderTable.getColumnModel().getColumn(i).setCellRenderer(rightRenderer);
        }

        JScrollPane scroll = new JScrollPane(orderTable);
        add(scroll, BorderLayout.CENTER);

        // ۳. پنل دکمه‌های مدیریتی
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        buttonPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        deleteBtn = new JButton("حذف فاکتور انتخاب شده");
        deleteAllBtn = new JButton("حذف همگانی فاکتورها");
        deleteAllBtn.setBackground(new Color(255, 220, 220));
        refreshBtn = new JButton("تازه‌سازی کل لیست");

        buttonPanel.add(deleteBtn);
        buttonPanel.add(deleteAllBtn);
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public void displayOrders(List<Order> orders) {
        model.setRowCount(0);
        for (Order o : orders) {
            model.addRow(new Object[]{
                    o.getId(),
                    (o.getCustomerId() == null || o.getCustomerId().equals("-1") || o.getCustomerId().equals("0") || o.getCustomerId().isEmpty()) ? "فروش عمومی" : o.getCustomerId(),
                    o.getOrderDate(),
                    String.format("%,d", o.getTotalAmount())
            });
        }
    }

    // 🌟 اصلاح شد: تبدیل خروجی به String برای جلوگیری از خطای کرش فاکتورهای متنی
    public String getSelectedOrderId() {
        int row = orderTable.getSelectedRow();
        if (row < 0) return null;
        return model.getValueAt(row, 0).toString();
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg, "پیام سیستم", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "خطای سیستم", JOptionPane.ERROR_MESSAGE);
    }

    public String getFromDate() { return fromDateFields.getText().trim(); }
    public String getToDate() { return toDateFields.getText().trim(); }
    public JButton getFilterBtn() { return filterBtn; }
    public JButton getDeleteBtn() { return deleteBtn; }
    public JButton getDeleteAllBtn() { return deleteAllBtn; }
    public JButton getRefreshBtn() { return refreshBtn; }
}