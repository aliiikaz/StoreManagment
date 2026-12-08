package com.storesystem.view;

import com.storesystem.controller.CustomerController;
import com.storesystem.model.Customer;

import javax.swing.*;
import java.awt.*;

public class CustomerDialog extends JDialog {

    private final CustomerController customerController;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField mobileField;

    private JButton saveButton;
    private JButton cancelButton;
    private boolean isSaved = false;
    private Customer existingCustomer = null;

    // حالت افزودن
    public CustomerDialog(Window owner) {
        super(owner, "افزودن مشتری جدید", ModalityType.APPLICATION_MODAL);
        this.customerController = new CustomerController();
        initializeUI();
    }

    // حالت ویرایش
    public CustomerDialog(Window owner, Customer customer) {
        super(owner, "ویرایش اطلاعات مشتری", ModalityType.APPLICATION_MODAL);
        this.customerController = new CustomerController();
        this.existingCustomer = customer;
        initializeUI();
        fillFields();
    }

    private void initializeUI() {
        setSize(400, 280);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(15, 15));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        Font farsiFont = new Font("Tahoma", Font.PLAIN, 13);
        Font boldFont = new Font("Tahoma", Font.BOLD, 13);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ۱. نام
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        JLabel lblForm = new JLabel("نام:");
        lblForm.setFont(farsiFont);
        formPanel.add(lblForm, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        firstNameField = new JTextField();
        firstNameField.setFont(farsiFont);
        formPanel.add(firstNameField, gbc);

        // ۲. نام خانوادگی
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        JLabel lblLast = new JLabel("نام خانوادگی:");
        lblLast.setFont(farsiFont);
        formPanel.add(lblLast, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        lastNameField = new JTextField();
        lastNameField.setFont(farsiFont);
        formPanel.add(lastNameField, gbc);

        // ۳. شماره موبایل
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        JLabel lblMobile = new JLabel("شماره موبایل:");
        lblMobile.setFont(farsiFont);
        formPanel.add(lblMobile, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        mobileField = new JTextField();
        mobileField.setFont(farsiFont);
        formPanel.add(mobileField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // دکمه‌ها
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        saveButton = new JButton(existingCustomer == null ? "ثبت مشتری" : "اعمال تغییرات");
        saveButton.setFont(boldFont);
        saveButton.setBackground(new Color(46, 204, 113));
        saveButton.setForeground(Color.WHITE);

        cancelButton = new JButton("انصراف");
        cancelButton.setFont(boldFont);
        cancelButton.setBackground(new Color(149, 165, 166));
        cancelButton.setForeground(Color.WHITE);

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        cancelButton.addActionListener(e -> dispose());
        saveButton.addActionListener(e -> handleSave());
    }

    private void fillFields() {
        if (existingCustomer != null) {
            firstNameField.setText(existingCustomer.getFirstName());
            lastNameField.setText(existingCustomer.getLastName());
            mobileField.setText(existingCustomer.getMobile());
        }
    }

    private void handleSave() {
        String first = firstNameField.getText().trim();
        String last = lastNameField.getText().trim();
        String mobile = mobileField.getText().trim();

        if (first.isEmpty() || last.isEmpty() || mobile.isEmpty()) {
            JOptionPane.showMessageDialog(this, "لطفاً تمامی فیلدها را پر کنید.", "خطا", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (mobile.length() != 11 || !mobile.startsWith("09")) {
            JOptionPane.showMessageDialog(this, "شماره موبایل وارد شده معتبر نیست (باید ۱۱ رقم و با ۰۹ شروع شود).", "خطا", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean success;
        if (existingCustomer == null) {
            success = customerController.addCustomer(first, last, mobile);
        } else {
            success = customerController.updateCustomer(existingCustomer.getId(), first, last, mobile);
        }

        if (success) {
            JOptionPane.showMessageDialog(this, "عملیات با موفقیت انجام شد.", "موفقیت", JOptionPane.INFORMATION_MESSAGE);
            isSaved = true;
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "خطا در ذخیره‌سازی اطلاعات!", "خطا", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isSaved() {
        return isSaved;
    }
}