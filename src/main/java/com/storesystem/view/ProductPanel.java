package com.storesystem.view;

import com.storesystem.controller.ProductController;
import com.storesystem.model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.Optional;

public class ProductPanel extends JPanel {

    private final ProductController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;

    public ProductPanel() {
        this.controller = new ProductController();
        initializeUI();
        loadProductData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        Font farsiFont = new Font("Tahoma", Font.PLAIN, 13);
        Font boldFont = new Font("Tahoma", Font.BOLD, 13);

        // جدول وسط برای نمایش محصولات
        String[] columns = {"کد محصول", "نام محصول", "قیمت (ریال)", "موجودی"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // غیرقابل ویرایش مستقیم سطرها
            }
        };

        table = new JTable(tableModel);
        table.setFont(farsiFont);
        table.setRowHeight(32);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JTableHeader header = table.getTableHeader();
        header.setFont(boldFont);
        header.setBackground(new Color(240, 240, 240));
        header.setReorderingAllowed(false);

        // راست‌چین کردن متن سطرها
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(rightRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // شاسی دکمه‌های پایین بر اساس عکس اول شما
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        actionsPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        addButton = new JButton("افزودن محصول");
        addButton.setFont(boldFont);
        addButton.setBackground(new Color(52, 152, 219)); // آبی
        addButton.setForeground(Color.WHITE);

        editButton = new JButton("ویرایش محصول");
        editButton.setFont(boldFont);
        editButton.setBackground(new Color(241, 196, 15)); // زرد/نارنجی ملایم
        editButton.setForeground(Color.BLACK);

        deleteButton = new JButton("حذف محصول");
        deleteButton.setFont(boldFont);
        deleteButton.setBackground(new Color(231, 76, 60)); // قرمز
        deleteButton.setForeground(Color.WHITE);

        actionsPanel.add(addButton);
        actionsPanel.add(editButton);
        actionsPanel.add(deleteButton);
        add(actionsPanel, BorderLayout.SOUTH);

        // ---- مدیریت اکشن دکمه‌ها ----

        // ۱. رویداد دکمه افزودن (باز کردن پاپ‌آپ افزودن)
        addButton.addActionListener(e -> {
            Window ancestor = SwingUtilities.getWindowAncestor(this);
            Frame owner = (ancestor instanceof Frame) ? (Frame) ancestor : null;

            ProductDialog dialog = new ProductDialog(owner);
            dialog.setVisible(true);

            if (dialog.isSaved()) {
                loadProductData(); // نوسازی جدول
            }
        });

        // ۲. رویداد دکمه ویرایش (باز کردن پاپ‌آپ با پر کردن مقادیر قبلی)
        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک مح صول را از جدول انتخاب کنید.", "اخطار", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int code = (int) tableModel.getValueAt(selectedRow, 0);
            Optional<Product> productOpt = controller.getProductByCode(code);

            if (productOpt.isPresent()) {
                Window ancestor = SwingUtilities.getWindowAncestor(this);
                Frame owner = (ancestor instanceof Frame) ? (Frame) ancestor : null;

                // ارسال محصول انتخاب شده به دایالوگ جهت ویرایش
                ProductDialog dialog = new ProductDialog(owner, productOpt.get());
                dialog.setVisible(true);

                if (dialog.isSaved()) {
                    loadProductData();
                }
            }
        });

        // ۳. رویداد دکمه حذف محصول
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "لطفاً یک محصول را جهت حذف انتخاب کنید.", "اخطار", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int code = (int) tableModel.getValueAt(selectedRow, 0);
            String name = (String) tableModel.getValueAt(selectedRow, 1);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "آیا از حذف محصول «" + name + "» مطمئن هستید؟",
                    "تایید حذف", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                if (controller.deleteProduct(code)) {
                    JOptionPane.showMessageDialog(this, "محصول با موفقیت حذف شد.");
                    loadProductData();
                } else {
                    JOptionPane.showMessageDialog(this, "خطا در حذف محصول.", "خطا", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void loadProductData() {
        tableModel.setRowCount(0);
        List<Product> products = controller.getAllProducts();
        for (Product p : products) {
            tableModel.addRow(new Object[]{p.getCode(), p.getName(), p.getPrice(), p.getStock()});
        }
    }
}