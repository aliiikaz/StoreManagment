package com.storesystem.view;

import com.storesystem.model.Category;
import javax.swing.*;
import java.awt.*;

public class CategoryDialog extends JDialog {

    private JTextField nameField;
    private JButton okBtn;
    private JButton cancelBtn;
    private boolean confirmed = false;

    public CategoryDialog(JFrame parent, Category category) {
        super(parent, "مدیریت اطلاعات دسته‌بندی", true);
        setSize(360, 160);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        createUI(category);
    }

    private void createUI(Category category) {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ردیف ۰: نام دسته‌بندی
        JLabel nameLabel = new JLabel("نام دسته‌بندی:");
        nameLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.1;
        mainPanel.add(nameLabel, gbc);

        nameField = new JTextField(15);
        nameField.setHorizontalAlignment(JTextField.RIGHT);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.9;
        mainPanel.add(nameField, gbc);

        // پر کردن فیلد در صورت حالت ویرایش
        if (category != null) {
            nameField.setText(category.getName());
        }

        // ردیف ۱: دکمه‌ها
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        okBtn = new JButton("ذخیره");
        cancelBtn = new JButton("انصراف");

        cancelBtn.addActionListener(e -> dispose());
        okBtn.addActionListener(e -> {
            if (validateInput()) {
                confirmed = true;
                dispose();
            }
        });

        buttonPanel.add(okBtn);
        buttonPanel.add(cancelBtn);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2; gbc.weightx = 1.0;
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }

    private boolean validateInput() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "لطفاً نام دسته‌بندی را وارد کنید.", "خطای ورودی", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public boolean isConfirmed() { return confirmed; }
    public String getCategoryName() { return nameField.getText().trim(); }
}