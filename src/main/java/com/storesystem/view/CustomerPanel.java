package com.storesystem.view;

import com.storesystem.controller.CustomerController;
import com.storesystem.model.Customer;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.Optional;

public class CustomerPanel extends JPanel {

    private final CustomerController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton;
    private JButton refreshButton;

    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;

    public CustomerPanel() {
        this.controller = new CustomerController();
        initializeUI();
        loadCustomerData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        Font farsiFont = new Font("Tahoma", Font.PLAIN, 13);
        Font boldFont = new Font("Tahoma", Font.BOLD, 13);

        // ==========================================
        // ۱. فرم بالا: بخش جستجوی شماره فرد
        // ==========================================
        JPanel topSearchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        topSearchPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        TitledBorder searchBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1), " جستجوی سریع مشتری "
        );
        searchBorder.setTitleFont(boldFont);
        searchBorder.setTitleJustification(TitledBorder.RIGHT);
        topSearchPanel.setBorder(searchBorder);

        JLabel searchLabel = new JLabel("شماره موبایل فرد:");
        searchLabel.setFont(farsiFont);
        topSearchPanel.add(searchLabel);

        searchField = new JTextField(20);
        searchField.setFont(farsiFont);
        searchField.setHorizontalAlignment(JTextField.CENTER);
        topSearchPanel.add(searchField);

        searchButton = new JButton("جستجو");
        searchButton.setFont(boldFont);
        searchButton.setBackground(new Color(52, 152, 219));
        searchButton.setForeground(Color.WHITE);
        topSearchPanel.add(searchButton);

        refreshButton = new JButton("نمایش همه");
        refreshButton.setFont(boldFont);
        topSearchPanel.add(refreshButton);

        add(topSearchPanel, BorderLayout.NORTH);

        // ==========================================
        // ۲. جدول وسط: لیست کل مشتریان
        // ==========================================
        String[] columns = {"شناسه مشتری", "نام", "نام خانوادگی", "شماره تماس"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(farsiFont);
        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JTableHeader header = table.getTableHeader();
        header.setFont(boldFont);
        header.setBackground(new Color(236, 240, 241));

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(rightRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ==========================================
        // ۳. بخش پایین: دکمه‌های عملیاتی (اصلاح شد)
        // ==========================================
        JPanel bottomActionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        bottomActionPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        addButton = new JButton("افزودن مشتری جدید");
        addButton.setFont(boldFont);
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);

        editButton = new JButton("ویرایش انتخاب شده");
        editButton.setFont(boldFont);
        editButton.setBackground(new Color(241, 196, 15));
        editButton.setForeground(Color.WHITE);

        deleteButton = new JButton("حذف مشتری");
        deleteButton.setFont(boldFont);
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);

        bottomActionPanel.add(addButton);
        bottomActionPanel.add(editButton);
        bottomActionPanel.add(deleteButton);
        add(bottomActionPanel, BorderLayout.SOUTH);

        // ==========================================
        // اکشن‌ها و رویدادهای دکمه‌ها
        // ==========================================

        // دکمه جستجو
        searchButton.addActionListener(e -> handleSearch());

        // دکمه ریفرش / نمایش همه
        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadCustomerData();
        });

        // دکمه افزودن
        addButton.addActionListener(e -> {
            Window owner = SwingUtilities.getWindowAncestor(this);
            CustomerDialog dialog = new CustomerDialog(owner);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                loadCustomerData();
            }
        });

        // دکمه ویرایش (اصلاح شد: تبدیل کست شناسه از int به String)
        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک مشتری را از جدول انتخاب کنید.", "اخطار", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String id = (String) tableModel.getValueAt(selectedRow, 0);
            String first = (String) tableModel.getValueAt(selectedRow, 1);
            String last = (String) tableModel.getValueAt(selectedRow, 2);
            String mobile = (String) tableModel.getValueAt(selectedRow, 3);

            Customer selectedCustomer = new Customer(id, first, last, mobile);

            Window owner = SwingUtilities.getWindowAncestor(this);
            CustomerDialog dialog = new CustomerDialog(owner, selectedCustomer);
            dialog.setVisible(true);
            if (dialog.isSaved()) {
                loadCustomerData();
            }
        });

        // دکمه حذف (اصلاح شد: تبدیل کست شناسه از int به String)
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک مشتری را جهت حذف انتخاب کنید.", "اخطار", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String id = (String) tableModel.getValueAt(selectedRow, 0);
            String fullName = tableModel.getValueAt(selectedRow, 1) + " " + tableModel.getValueAt(selectedRow, 2);

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "آیا از حذف مشتری «" + fullName + "» مطمئن هستید؟",
                    "تایید حذف",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                controller.deleteCustomer(id);
                JOptionPane.showMessageDialog(this, "مشتری با موفقیت حذف شد.", "موفقیت", JOptionPane.INFORMATION_MESSAGE);
                loadCustomerData();
            }
        });
    }

    private void loadCustomerData() {
        tableModel.setRowCount(0);
        List<Customer> customers = controller.getAllCustomers();
        for (Customer c : customers) {
            tableModel.addRow(new Object[]{c.getId(), c.getFirstName(), c.getLastName(), c.getMobile()});
        }
    }

    private void handleSearch() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            loadCustomerData();
            return;
        }

        Optional<Customer> result = controller.searchCustomerByMobile(text);
        tableModel.setRowCount(0);
        if (result.isPresent()) {
            Customer c = result.get();
            tableModel.addRow(new Object[]{c.getId(), c.getFirstName(), c.getLastName(), c.getMobile()});
        } else {
            JOptionPane.showMessageDialog(this, "مشتری با این شماره موبایل یافت نشد.", "نتیجه جستجو", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}