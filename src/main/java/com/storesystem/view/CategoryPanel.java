package com.storesystem.view;

import com.storesystem.controller.CategoryController;
import com.storesystem.model.Category;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class CategoryPanel extends JPanel {

    private final CategoryController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField nameField;
    private JButton addButton;
    private JButton deleteButton;
    private JButton editButton;

    public CategoryPanel() {
        this.controller = new CategoryController(this);
        initializeUI();
        loadCategoryData();
    }

    private void initializeUI() {
        // تنظیم چیدمان اصلی و راست‌چین کردن کل پنل
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // تشکیل فونت استاندارد برای متن‌های فارسی و زیباسازی پنجره
        Font farsiFont = new Font("Tahoma", Font.PLAIN, 13);
        Font boldFont = new Font("Tahoma", Font.BOLD, 13);

        // ==========================================
        // ۱. فرم بالا: افزودن و ویرایش دسته‌بندی (مطابق عکس)
        // ==========================================
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        TitledBorder titledBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                " مدیریت دسته‌بندی‌ها "
        );
        titledBorder.setTitleFont(boldFont);
        titledBorder.setTitleJustification(TitledBorder.RIGHT);
        formPanel.setBorder(titledBorder);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // برچسب نام دسته‌بندی
        JLabel nameLabel = new JLabel("نام دسته‌بندی جدید:");
        nameLabel.setFont(farsiFont);
        nameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        formPanel.add(nameLabel, gbc);

        // فیلد متنی ورودی
        nameField = new JTextField(25);
        nameField.setFont(farsiFont);
        nameField.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        formPanel.add(nameField, gbc);

        // پنل دکمه‌های عملیاتی داخل فرم
        JPanel buttonGroupPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonGroupPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        addButton = new JButton("افزودن دسته‌بندی");
        addButton.setFont(boldFont);
        addButton.setBackground(new Color(46, 204, 113)); // رنگ سبز ملایم دکمه ثبت
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        editButton = new JButton("ویرایش انتخاب شده");
        editButton.setFont(boldFont);
        editButton.setBackground(new Color(52, 152, 219)); // رنگ آبی ملایم ویرایش
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);

        buttonGroupPanel.add(addButton);
        buttonGroupPanel.add(editButton);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(buttonGroupPanel, gbc);

        add(formPanel, BorderLayout.NORTH);

        // ==========================================
        // ۲. جدول وسط: نمایش لیست دسته‌بندی‌ها با استایل تمیز
        // ==========================================
        String[] columns = {"شناسه دسته‌بندی", "نام دسته‌بندی"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // غیرقابل ویرایش مستقیم درون خانه‌های جدول
            }
        };

        table = new JTable(tableModel);
        table.setFont(farsiFont);
        table.setRowHeight(30); // ارتفاع بلندتر سطرها برای خوانایی شبیه عکس
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // استایل هدر جدول
        JTableHeader header = table.getTableHeader();
        header.setFont(boldFont);
        header.setBackground(new Color(236, 240, 241));
        header.setReorderingAllowed(false);

        // راست‌چین کردن محتویات خانه‌های جدول
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        table.getColumnModel().getColumn(0).setCellRenderer(rightRenderer);
        table.getColumnModel().getColumn(1).setCellRenderer(rightRenderer);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ==========================================
        // ۳. بخش پایین: دکمه حذف سطرها
        // ==========================================
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        deleteButton = new JButton("حذف دسته‌بندی");
        deleteButton.setFont(boldFont);
        deleteButton.setBackground(new Color(231, 76, 60)); // رنگ قرمز دکمه حذف
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        bottomPanel.add(deleteButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // ==========================================
        // اکشن‌ها و رویدادهای دکمه‌ها (اتصال به کنترلر)
        // ==========================================

        // رویداد افزودن دسته‌بندی
        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "لطفاً نام دسته‌بندی را وارد کنید.", "خطا", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean success = controller.addCategory(name);
            if (success) {
                JOptionPane.showMessageDialog(this, "دسته‌بندی با موفقیت ثبت شد.", "موفقیت", JOptionPane.INFORMATION_MESSAGE);
                nameField.setText("");
                loadCategoryData();
            } else {
                JOptionPane.showMessageDialog(this, "خطا در ثبت! نام وارد شده معتبر نیست.", "خطا", JOptionPane.ERROR_MESSAGE);
            }
        });

        // رویداد ویرایش دسته‌بندی
        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک دسته‌بندی را از جدول انتخاب کنید.", "اخطار", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = (int) tableModel.getValueAt(selectedRow, 0);
            String currentName = (String) tableModel.getValueAt(selectedRow, 1);

            String newName = JOptionPane.showInputDialog(this, "نام جدید دسته‌بندی را وارد کنید:", currentName);
            if (newName != null && !newName.trim().isEmpty()) {
                boolean success = controller.updateCategory(id, newName.trim());
                if (success) {
                    JOptionPane.showMessageDialog(this, "دسته‌بندی با موفقیت ویرایش شد.", "موفقیت", JOptionPane.INFORMATION_MESSAGE);
                    loadCategoryData();
                } else {
                    JOptionPane.showMessageDialog(this, "خطا در ویرایش دسته‌بندی!", "خطا", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // رویداد حذف دسته‌بندی
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک دسته‌بندی را جهت حذف انتخاب کنید.", "اخطار", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = (int) tableModel.getValueAt(selectedRow, 0);
            String name = (String) tableModel.getValueAt(selectedRow, 1);

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "آیا از حذف دسته‌بندی «" + name + "» مطمئن هستید؟",
                    "تایید حذف",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = controller.deleteCategory(id);
                if (success) {
                    JOptionPane.showMessageDialog(this, "دسته‌بندی مورد نظر با موفقیت حذف شد.", "موفقیت", JOptionPane.INFORMATION_MESSAGE);
                    loadCategoryData();
                } else {
                    JOptionPane.showMessageDialog(this, "خطا در حذف! احتمالاً این دسته به محصولاتی متصل است.", "خطا", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // متد بارگذاری و نوسازی داده‌ها از لایه سرویس به فرانت‌اند
    private void loadCategoryData() {
        tableModel.setRowCount(0);
        List<Category> categories = controller.getAllCategories();
        for (Category cat : categories) {
            tableModel.addRow(new Object[]{cat.getId(), cat.getName()});
        }
    }
}