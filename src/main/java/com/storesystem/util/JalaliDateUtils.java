package com.storesystem.util;

public class JalaliDateUtils {

    // تاریخ امروز (yyyy/MM/dd)
    // نوت: این یک نسخه ساده است
    public static String getTodayJalali() {
        // برای سادگی از یک تاریخ ثابت استفاده می‌کنیم
        // می‌تونی بعدا یک کتابخانه استفاده کنی
        return "1405/03/15";
    }

    // تقسیم تاریخ
    public static int[] parseJalaliDate(String date) {
        String[] parts = date.split("/");
        int[] result = new int[3];
        result[0] = Integer.parseInt(parts[0]); // سال
        result[1] = Integer.parseInt(parts[1]); // ماه
        result[2] = Integer.parseInt(parts[2]); // روز
        return result;
    }

    // مقایسه دو تاریخ
    public static int compareJalaliDates(String date1, String date2) {
        int[] d1 = parseJalaliDate(date1);
        int[] d2 = parseJalaliDate(date2);

        // مقایسه سال
        if (d1[0] != d2[0]) {
            return d1[0] < d2[0] ? -1 : 1;
        }

        // مقایسه ماه
        if (d1[1] != d2[1]) {
            return d1[1] < d2[1] ? -1 : 1;
        }

        // مقایسه روز
        if (d1[2] != d2[2]) {
            return d1[2] < d2[2] ? -1 : 1;
        }

        return 0; // برابر
    }

    // چک کردن آیا تاریخ در بازه است
    public static boolean isDateInRange(String date, String fromDate, String toDate) {
        int cmpFrom = compareJalaliDates(date, fromDate);
        int cmpTo = compareJalaliDates(date, toDate);

        return cmpFrom >= 0 && cmpTo <= 0;
    }
}