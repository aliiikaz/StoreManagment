package com.storesystem;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.storesystem.view.MainFrame;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        try {
            // فعال‌سازی تم روشن و تخت فلت‌لف
            // ۱. فعال‌سازی پوسته مدرن و صنعتی FlatLaf بر اساس استاندارد سند پروژه
            FlatDarkLaf.install();

            // جایگزینی لک‌واند‌فیل پیش‌فرض سیستم با ساختار FlatLaf
            UIManager.setLookAndFeel(new FlatLightLaf());

            // ۲. تنظیم جهت پیش‌فرض تمام پنجره‌ها و کامپوننت‌ها به راست‌به‌چپ (RTL فارسی)
            UIManager.put("Component.defaultOrientation", ComponentOrientation.RIGHT_TO_LEFT);

            // ۳. تنظیم یکپارچه فونت استاندارد تاهوما (Tahoma) برای کل زیرسیستم‌های گرافیکی
            Font f = new Font("Tahoma", Font.PLAIN, 12);
            Font boldFont = new Font("Tahoma", Font.BOLD, 12);
            Font titleFont = new Font("Tahoma", Font.BOLD, 11);

            UIManager.put("Label.font", f);
            UIManager.put("Button.font", f);
            UIManager.put("Table.font", f);
            UIManager.put("TableHeader.font", boldFont);
            UIManager.put("ComboBox.font", f);
            UIManager.put("TextField.font", f);
            UIManager.put("TextArea.font", f);
            UIManager.put("Spinner.font", f);
            UIManager.put("TabbedPane.font", boldFont);
            UIManager.put("TitledBorder.font", titleFont);

            // ۴. کاستومایز کردن استایل جداول و تب‌ها در FlatLaf برای شکیل‌تر شدن ظاهر
            UIManager.put("TableHeader.background", new Color(240, 242, 245));
            UIManager.put("Table.rowHeight", 28);
            UIManager.put("TabbedPane.selectedBackground", new Color(52, 152, 219));
            UIManager.put("TabbedPane.selectedForeground", Color.WHITE);

        } catch (Exception e) {
            System.err.println("خطا در بارگذاری پوسته FlatLaf! سیستم به پوسته پیش‌فرض ویندوز سوئیچ می‌کند.");
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        // ۵. اجرای امن و سنکرونایز شده‌ی رشته‌ی اصلی رابط کاربری (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            // باز شدن پنجره به صورت کاملاً ماکسیمایز و تمام صفحه در بدو ورود (اختیاری اما شکیل‌تر)
            mainFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            mainFrame.setVisible(true);
        });
    }
}