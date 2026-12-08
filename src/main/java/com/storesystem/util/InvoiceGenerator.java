package com.storesystem.util;

import com.storesystem.model.Customer;
import com.storesystem.model.Order;
import com.storesystem.model.OrderItem;
import com.storesystem.config.Constants;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class InvoiceGenerator {

    // تولید فاکتور
    public static void generateInvoice(Order order, Customer customer) {
        try {
            String fileName = Constants.INVOICES_FOLDER + "/" + order.getId() + "_invoice.txt";
            FileWriter writer = new FileWriter(fileName);

            // نوشتن فاکتور
            writer.write("════════════════════════════════════════════════════\n");
            writer.write("                 سامانه مدیریت فروشگاه\n");
            writer.write("                       فاکتور فروش\n");
            writer.write("════════════════════════════════════════════════════\n\n");

            // اطلاعات سفارش
            writer.write("شماره سفارش: " + order.getId() + "\n");
            writer.write("تاریخ: " + order.getOrderDate() + "\n");
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            writer.write("زمان: " + now.format(formatter) + "\n\n");

            // اطلاعات مشتری
            writer.write("─────────────────────────────────────────────────────\n");
            writer.write("مشتری: " + customer.getFullName() + "\n");
            writer.write("موبایل: " + customer.getMobile() + "\n");
            writer.write("─────────────────────────────────────────────────────\n\n");

            // جدول اقلام
            writer.write("| کد  | نام محصول           | تعداد | قیمت واحد | جمع       |\n");
            writer.write("|─────┼─────────────────────┼───────┼───────────┼───────────|\n");

            for (OrderItem item : order.getItems()) {
                writer.write(String.format("| %3d | %-19s | %5d | %9d | %9d |\n",
                        item.getProductCode(),
                        item.getProductName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getTotalPrice()
                ));
            }

            writer.write("|─────┴─────────────────────┴───────┴───────────┴───────────|\n");
            writer.write(String.format("|                           جمع کل: %20d ریال |\n",
                    order.getTotalAmount()));
            writer.write("└──────────────────────────────────────────────────────────────┘\n\n");

            writer.write("════════════════════════════════════════════════════\n");
            writer.write("        متشکریم - خریدتان را قدر می‌دانیم\n");
            writer.write("════════════════════════════════════════════════════\n");

            writer.close();
            System.out.println("✓ فاکتور ذخیره شد: " + fileName);

        } catch (IOException e) {
            System.err.println("✗ خطا: " + e.getMessage());
        }
    }
}