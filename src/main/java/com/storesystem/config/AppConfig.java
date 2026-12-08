package com.storesystem.config;

import java.io.File;

public class AppConfig {

    public static void initializeFolders() {
        // ایجاد پوشه data
        File dataFolder = new File(Constants.DATA_FOLDER);
        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
            System.out.println("✓ پوشه data ایجاد شد");
        }

        // ایجاد پوشه invoices
        File invoicesFolder = new File(Constants.INVOICES_FOLDER);
        if (!invoicesFolder.exists()) {
            invoicesFolder.mkdirs();
            System.out.println("✓ پوشه invoices ایجاد شد");
        }
    }
}