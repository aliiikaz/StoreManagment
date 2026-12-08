package com.storesystem.util;

public class ValidatorUtils {

    // اعتبارسنجی موبایل ایران (0912xxxxxxx)
    public static boolean isValidIranMobile(String mobile) {
        // null یا خالی
        if (mobile == null || mobile.isEmpty()) {
            return false;
        }

        // طول 11
        if (mobile.length() != 11) {
            return false;
        }

        // شروع با 09
        if (!mobile.startsWith("09")) {
            return false;
        }

        // تمام کاراکتر‌ها عدد باشند
        for (int i = 0; i < mobile.length(); i++) {
            if (!Character.isDigit(mobile.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // اعتبارسنجی نام
    public static boolean isValidName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }

        String trimmed = name.trim();

        // حداقل 2 کاراکتر
        if (trimmed.length() < 2) {
            return false;
        }

        // حداکثر 50 کاراکتر
        if (trimmed.length() > 50) {
            return false;
        }

        return true;
    }

    // اعتبارسنجی قیمت
    public static boolean isValidPrice(long price) {
        return price > 0 && price <= 999_999_999L;
    }

    // اعتبارسنجی موجودی
    public static boolean isValidStock(int stock) {
        return stock >= 0 && stock <= 999_999;
    }

    // اعتبارسنجی تعداد
    public static boolean isValidQuantity(int quantity) {
        return quantity > 0 && quantity <= 999_999;
    }
}