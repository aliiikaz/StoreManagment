package com.storesystem.view;

import com.storesystem.model.Customer;
import com.storesystem.model.Order;
import com.storesystem.model.OrderItem;
import com.storesystem.model.Product;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class OrderPanel extends JPanel {

    private JLabel selectedCustomerLabel;
    private JButton selectCustomerBtn;
    private JButton newCustomerBtn;

    private JTable productTable;
    private DefaultTableModel productModel;
    private JTextField productSearchField;
    private JComboBox<String> categoryFilterCombo;
    private JButton addToCartBtn;
    private JSpinner quantitySpinner;

    private JTable cartTable;
    private DefaultTableModel cartModel;
    private JButton removeBtn;
    private JButton editQtyBtn;
    private JButton refreshBtn;
    private JButton clearBtn;
    private JLabel totalLabel;
    private JButton checkoutBtn;

    private Order currentOrder;
    private Customer selectedCustomer;

    public OrderPanel() {
        currentOrder = new Order();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // ۱. بخش اطلاعات مشتری
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        topPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "اطلاعات خریدار فاکتور",
                TitledBorder.RIGHT, TitledBorder.TOP));

        newCustomerBtn = new JButton("➕ مشتری جدید");
        selectCustomerBtn = new JButton("🔍 انتخاب مشتری از لیست...");

        selectedCustomerLabel = new JLabel("مشتری انتخاب شده: فروش عمومی (کاربر مهمان)");
        selectedCustomerLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        selectedCustomerLabel.setForeground(new Color(50, 50, 50));

        topPanel.add(newCustomerBtn);
        topPanel.add(selectCustomerBtn);
        topPanel.add(Box.createHorizontalStrut(10));
        topPanel.add(selectedCustomerLabel);

        add(topPanel, BorderLayout.NORTH);

        // ۲. بخش مرکزی
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        // پانل سمت راست: سبد خرید
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        rightPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "سبد خرید فعلی مشتری",
                TitledBorder.RIGHT, TitledBorder.TOP));

        String[] cartColumns = {"کد کالا", "نام کالا", "قیمت واحد", "تعداد", "جمع کل (ریال)"};
        cartModel = new DefaultTableModel(cartColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        cartTable = new JTable(cartModel);
        cartTable.setRowHeight(28); // اصلاح شد
        cartTable.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        cartTable.getTableHeader().setReorderingAllowed(false);

        cartTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        cartTable.getColumnModel().getColumn(1).setCellRenderer(rightRenderer);
        cartTable.getColumnModel().getColumn(2).setCellRenderer(rightRenderer);
        cartTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        cartTable.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);

        rightPanel.add(new JScrollPane(cartTable), BorderLayout.CENTER);

        JPanel rightBottomPanel = new JPanel(new BorderLayout());
        rightBottomPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel rightButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        rightButtons.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        refreshBtn = new JButton("رفرش");
        checkoutBtn = new JButton("💳 تسویه و ثبت");
        checkoutBtn.setBackground(new Color(46, 204, 113));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFont(new Font("Tahoma", Font.BOLD, 12));

        removeBtn = new JButton("حذف قلم");
        editQtyBtn = new JButton("ویرایش تعداد");
        clearBtn = new JButton("🗑️ خالی کردن سبد");

        rightButtons.add(refreshBtn);
        rightButtons.add(checkoutBtn);
        rightButtons.add(removeBtn);
        rightButtons.add(editQtyBtn);
        rightButtons.add(clearBtn);

        totalLabel = new JLabel("جمع کل: 0 ریال  ");
        totalLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        totalLabel.setForeground(new Color(192, 57, 43));
        totalLabel.setHorizontalAlignment(SwingConstants.LEFT);

        rightBottomPanel.add(rightButtons, BorderLayout.CENTER);
        rightBottomPanel.add(totalLabel, BorderLayout.WEST);
        rightPanel.add(rightBottomPanel, BorderLayout.SOUTH);

        // پانل سمت چپ: لیست کالاها
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        leftPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "لیست کالاهای موجود در انبار فروشگاه",
                TitledBorder.RIGHT, TitledBorder.TOP));

        JPanel leftTopPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        leftTopPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        leftTopPanel.add(new JLabel("جستجو کالا:"));
        productSearchField = new JTextField(12);
        leftTopPanel.add(productSearchField);
        leftTopPanel.add(new JLabel("دسته‌ب بندی:"));
        categoryFilterCombo = new JComboBox<>(new String[]{"همه"});
        leftTopPanel.add(categoryFilterCombo);
        leftPanel.add(leftTopPanel, BorderLayout.NORTH);

        String[] productColumns = {"کد کالا", "نام کالا", "قیمت (ریال)", "موجودی انبار"};
        productModel = new DefaultTableModel(productColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        productTable = new JTable(productModel);
        productTable.setRowHeight(28);
        productTable.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        productTable.getTableHeader().setReorderingAllowed(false);

        productTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        productTable.getColumnModel().getColumn(1).setCellRenderer(rightRenderer);
        productTable.getColumnModel().getColumn(2).setCellRenderer(rightRenderer);
        productTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        leftPanel.add(new JScrollPane(productTable), BorderLayout.CENTER);

        JPanel leftBottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5)); // اصلاح شد
        leftBottomPanel.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        leftBottomPanel.add(new JLabel("تعداد جهت افزودن:"));
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        quantitySpinner.setPreferredSize(new Dimension(65, 26));
        leftBottomPanel.add(quantitySpinner);

        addToCartBtn = new JButton("📥 افزودن به سبد خرید فاکتور");
        addToCartBtn.setBackground(new Color(52, 152, 219));
        addToCartBtn.setForeground(Color.WHITE);
        addToCartBtn.setFont(new Font("Tahoma", Font.BOLD, 12));
        addToCartBtn.setPreferredSize(new Dimension(190, 30));
        leftBottomPanel.add(addToCartBtn);

        leftPanel.add(leftBottomPanel, BorderLayout.SOUTH);

        gbc.gridx = 0; gbc.weightx = 0.5;
        centerPanel.add(rightPanel, gbc);

        gbc.gridx = 1; gbc.weightx = 0.5;
        centerPanel.add(leftPanel, gbc);

        add(centerPanel, BorderLayout.CENTER);
    }

    public void updateProductsList(List<Product> products) {
        productModel.setRowCount(0);
        for (Product p : products) {
            productModel.addRow(new Object[]{
                    p.getCode(),
                    p.getName(),
                    String.format("%,d", p.getPrice()),
                    p.getStock()
            });
        }
    }

    public void setSelectedCustomer(Customer customer) {
        this.selectedCustomer = customer;
        if (customer != null) {
            selectedCustomerLabel.setText("مشتری: " + customer.getFirstName() + " " + customer.getLastName() + " - " + customer.getMobile());
            selectedCustomerLabel.setForeground(new Color(41, 128, 185));
        } else {
            selectedCustomerLabel.setText("مشتری انتخاب شده: فروش عمومی (کاربر مهمان)");
            selectedCustomerLabel.setForeground(new Color(50, 50, 50));
        }
    }

    public void refreshCartTable() {
        cartModel.setRowCount(0);
        for (OrderItem item : currentOrder.getItems()) {
            cartModel.addRow(new Object[]{
                    item.getProductCode(),
                    item.getProductName(),
                    String.format("%,d", item.getUnitPrice()),
                    item.getQuantity(),
                    String.format("%,d", item.getTotalPrice())
            });
        }
        updateTotalLabel();
    }

    public void removeSelectedRow() {
        int row = cartTable.getSelectedRow();
        if (row >= 0) {
            currentOrder.getItems().remove(row);
            refreshCartTable();
        } else {
            showError("لطفاً یک سطر از سبد خرید را جهت حذف انتخاب کنید.");
        }
    }

    private void updateTotalLabel() {
        long total = 0;
        for (OrderItem item : currentOrder.getItems()) {
            total += item.getTotalPrice();
        }
        currentOrder.setTotalAmount(total);
        totalLabel.setText("جمع کل: " + String.format("%,d", total) + " ریال");
    }

    public Product getSelectedProduct() {
        int row = productTable.getSelectedRow();
        if (row < 0) return null;

        int code = (int) productModel.getValueAt(row, 0);
        String name = (String) productModel.getValueAt(row, 1);
        String priceStr = productModel.getValueAt(row, 2).toString().replace(",", "");
        long price = Long.parseLong(priceStr);
        int stock = (int) productModel.getValueAt(row, 3);

        return new Product(code, name, price, stock, 0);
    }

    public int getSelectedCartRow() { return cartTable.getSelectedRow(); }
    public Order getCurrentOrder() { return currentOrder; }
    public Customer getSelectedCustomer() { return selectedCustomer; }
    public int getQuantity() { return (int) quantitySpinner.getValue(); }

    public JButton getSelectCustomerBtn() { return selectCustomerBtn; }
    public JButton getNewCustomerBtn() { return newCustomerBtn; }
    public JButton getAddToCartBtn() { return addToCartBtn; }
    public JButton getRemoveBtn() { return removeBtn; }
    public JButton getClearBtn() { return clearBtn; }
    public JButton getCheckoutBtn() { return checkoutBtn; }
    public JButton getRefreshBtn() { return refreshBtn; }
    public JButton getEditQtyBtn() { return editQtyBtn; }

    public void showMessage(String msg) { JOptionPane.showMessageDialog(this, msg, "سیستم", JOptionPane.INFORMATION_MESSAGE); }
    public void showError(String msg) { JOptionPane.showMessageDialog(this, msg, "خطا", JOptionPane.ERROR_MESSAGE); }
}