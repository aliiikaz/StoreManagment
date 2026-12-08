package com.storesystem.view;

import com.storesystem.controller.CategoryController;
import com.storesystem.controller.ProductController;
import com.storesystem.model.Category;
import com.storesystem.model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProductDialog extends JDialog {

    private final ProductController productController;
    private final CategoryController categoryController;

    private JTextField nameField;
    private JTextField priceField;
    private JTextField stockField;
    private JComboBox<Category> categoryComboBox;

    private JButton saveButton;
    private JButton cancelButton;
    private boolean isSaved = false;
    private Product existingProduct = null; // برای زمان ویرایش

    // سازنده برای حالت "افزودن محصول جدید"
    public ProductDialog(Frame owner) {
        super(owner, "افزودن محصول جدید", true);
        this.productController = new ProductController();
        this.categoryController = new CategoryController();
        initializeUI();
        loadCategories();
    }

    // سازنده برای حالت "ویرایش محصول موجود"
    public ProductDialog(Frame owner, Product product) {
        super(owner, "ویرایش محصول", true);
        this.productController = new ProductController();
        this.categoryController = new CategoryController();
        this.existingProduct = product;
        initializeUI();
        loadCategories();
        fillFieldsWithExistingData();
    }

    private void initializeUI() {
        setSize(420, 320);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(15, 15));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        Font farsiFont = new Font("Tahoma", Font.PLAIN, 13);
        Font boldFont = new Font("Tahoma", Font.BOLD, 13);

        // پنل میانی برای فیلدهای ورودی طبق ساختار عکس شما
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ۱. نام محصول
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        JLabel nameLabel = new JLabel("نام محصول:");
        nameLabel.setFont(farsiFont);
        formPanel.add(nameLabel, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        nameField = new JTextField();
        nameField.setFont(farsiFont);
        nameField.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(nameField, gbc);

        // ۲. قیمت محصول
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        JLabel priceLabel = new JLabel("قیمت (ریال):");
        priceLabel.setFont(farsiFont);
        formPanel.add(priceLabel, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        priceField = new JTextField();
        priceField.setFont(farsiFont);
        formPanel.add(priceField, gbc);

        // ۳. تعداد موجودی
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        JLabel stockLabel = new JLabel("تعداد موجودی:");
        stockLabel.setFont(farsiFont);
        formPanel.add(stockLabel, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        stockField = new JTextField();
        stockField.setFont(farsiFont);
        formPanel.add(stockField, gbc);

        // ۴. کمبوباکس دسته‌بندی
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        JLabel catLabel = new JLabel("دسته‌بندی:");
        catLabel.setFont(farsiFont);
        formPanel.add(catLabel, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        categoryComboBox = new JComboBox<>();
        categoryComboBox.setFont(farsiFont);
        categoryComboBox.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.add(categoryComboBox, gbc);

        add(formPanel, BorderLayout.CENTER);

        // پنل دکمه‌های پایین طبق نقشه دوم شما
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        saveButton = new JButton(existingProduct == null ? "ثبت محصول" : "اعمال تغییرات");
        saveButton.setFont(boldFont);
        saveButton.setBackground(new Color(46, 204, 113)); // سبز ملایم
        saveButton.setForeground(Color.WHITE);

        cancelButton = new JButton("انصراف");
        cancelButton.setFont(boldFont);
        cancelButton.setBackground(new Color(149, 165, 166)); // خاکستری
        cancelButton.setForeground(Color.WHITE);

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // رویداد دکمه‌ها
        cancelButton.addActionListener(e -> dispose());

        saveButton.addActionListener(e -> handleSave());
    }

    private void loadCategories() {
        List<Category> categories = categoryController.getAllCategories();
        for (Category cat : categories) {
            categoryComboBox.addItem(cat);
        }
    }

    private void fillFieldsWithExistingData() {
        if (existingProduct != null) {
            nameField.setText(existingProduct.getName());
            priceField.setText(String.valueOf(existingProduct.getPrice()));
            stockField.setText(String.valueOf(existingProduct.getStock()));

            // ست کردن دسته‌بندی فعلی در کمبوباکس
            for (int i = 0; i < categoryComboBox.getItemCount(); i++) {
                Category cat = categoryComboBox.getItemAt(i);
                if (cat.getId() == existingProduct.getCategoryId()) {
                    categoryComboBox.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void handleSave() {
        String name = nameField.getText().trim();
        String priceStr = priceField.getText().trim();
        String stockStr = stockField.getText().trim();
        Category selectedCategory = (Category) categoryComboBox.getSelectedItem();

        if (name.isEmpty() || priceStr.isEmpty() || stockStr.isEmpty() || selectedCategory == null) {
            JOptionPane.showMessageDialog(this, "لطفاً تمامی فیلدها را پر کنید.", "خطا", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            long price = Long.parseLong(priceStr);
            int stock = Integer.parseInt(stockStr);

            boolean success;
            if (existingProduct == null) {
                // ثبت محصول جدید
                success = productController.addProduct(name, price, stock, selectedCategory.getId());
            } else {
                // ویرایش محصول موجود
                success = productController.updateProduct(existingProduct.getCode(), name, price, stock, selectedCategory.getId());
            }

            if (success) {
                JOptionPane.showMessageDialog(this, "عملیات با موفقیت انجام شد.", "موفقیت", JOptionPane.INFORMATION_MESSAGE);
                isSaved = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "خطا در اعتبارسنجی مقادیر! (نام باید بین ۲ تا ۵۰ کاراکتر باشد)", "خطا", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "قیمت و موجودی باید به صورت عددی وارد شوند.", "خطا", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() {
        return isSaved;
    }
}