package com.storesystem.util;

import java.io.File;

public class FileUtils {

    // ایجاد فایل اگر وجود ندارد
    public static void createFileIfNotExists(String filePath) {
        File file = new File(filePath);
        try {
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("✓ فایل ایجاد شد: " + filePath);
            }
        } catch (Exception e) {
            System.err.println("خطا: " + e.getMessage());
        }
    }

    // چک کردن وجود فایل
    public static boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }

    // دریافت اندازه فایل
    public static long getFileSize(String filePath) {
        File file = new File(filePath);
        return file.exists() ? file.length() : 0;
    }

    // حذف فایل
    public static boolean deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }
}