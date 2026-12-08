package com.storesystem.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.storesystem.config.Constants;
import com.storesystem.model.Product;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private ObjectMapper mapper = new ObjectMapper();
    private String filePath = Constants.PRODUCTS_FILE;

    // بارگذاری تمام محصول‌ها
    public List<Product> loadAll() {
        try {
            File file = new File(filePath);
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }
            return mapper.readValue(file, new TypeReference<List<Product>>() {});
        } catch (Exception e) {
            System.err.println("خطا در بارگذاری: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ذخیره تمام محصول‌ها
    public void saveAll(List<Product> products) {
        try {
            new File(filePath).getParentFile().mkdirs();
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), products);
        } catch (Exception e) {
            System.err.println("خطا در ذخیره: " + e.getMessage());
        }
    }

    // افزودن محصول جدید
    public void add(Product product) {
        List<Product> products = loadAll();

        // پیدا کردن بزرگترین کد
        int maxCode = 0;
        for (Product p : products) {
            if (p.getCode() > maxCode) {
                maxCode = p.getCode();
            }
        }

        product.setCode(maxCode + 1);
        products.add(product);
        saveAll(products);
        System.out.println("✓ محصول اضافه شد: کد " + product.getCode());
    }

    // دریافت تمام محصول‌ها
    public List<Product> findAll() {
        return loadAll();
    }

    // پیدا کردن محصول با کد
    public Optional<Product> findByCode(int code) {
        List<Product> products = loadAll();
        for (Product p : products) {
            if (p.getCode() == code) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    // پیدا کردن محصول‌های یک دسته‌بندی
    public List<Product> findByCategory(int categoryId) {
        List<Product> result = new ArrayList<>();
        List<Product> products = loadAll();

        for (Product p : products) {
            if (p.getCategoryId() == categoryId) {
                result.add(p);
            }
        }
        return result;
    }

    // بروزرسانی محصول
    public void update(Product product) {
        List<Product> products = loadAll();

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCode() == product.getCode()) {
                products.set(i, product);
                saveAll(products);
                System.out.println("✓ محصول بروزرسانی شد");
                return;
            }
        }
        System.out.println("✗ محصول پیدا نشد");
    }

    // حذف محصول
    public void deleteByCode(int code) {
        List<Product> products = loadAll();

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getCode() == code) {
                products.remove(i);
                saveAll(products);
                System.out.println("✓ محصول حذف شد");
                return;
            }
        }
        System.out.println("✗ محصول پیدا نشد");
    }

    // کاهش موجودی
    public void decreaseStock(int code, int quantity) {
        Optional<Product> product = findByCode(code);

        if (product.isPresent()) {
            Product p = product.get();
            if (p.getStock() >= quantity) {
                p.setStock(p.getStock() - quantity);
                update(p);
            } else {
                System.out.println("✗ موجودی ناکافی");
            }
        }
    }
}