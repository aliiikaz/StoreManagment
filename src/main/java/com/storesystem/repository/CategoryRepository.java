package com.storesystem.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.storesystem.config.Constants;
import com.storesystem.model.Category;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CategoryRepository {

    private ObjectMapper mapper = new ObjectMapper();
    private String filePath = Constants.CATEGORIES_FILE;

    // بارگذاری از فایل JSON
    public List<Category> loadAll() {
        try {
            File file = new File(filePath);
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }
            return mapper.readValue(file, new TypeReference<List<Category>>() {});
        } catch (Exception e) {
            System.err.println("خطا در بارگذاری: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ذخیره در فایل JSON
    public void saveAll(List<Category> categories) {
        try {
            new File(filePath).getParentFile().mkdirs();
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), categories);
        } catch (Exception e) {
            System.err.println("خطا در ذخیره: " + e.getMessage());
        }
    }

    // افزودن دسته‌بندی جدید با شناسه خودکار
    public void add(Category category) {
        List<Category> categories = loadAll();
        int maxId = 0;
        for (Category c : categories) {
            if (c.getId() > maxId) {
                maxId = c.getId();
            }
        }
        category.setId(maxId + 1);
        categories.add(category);
        saveAll(categories);
    }

    // اصلاح شد: فراخوانی لودر به جای فراخوانی مجدد خودش
    public List<Category> findAll() {
        return loadAll();
    }

    // پیدا کردن با ID
    public Optional<Category> findById(int id) {
        for (Category c : loadAll()) {
            if (c.getId() == id) {
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    // ویرایش دسته‌بندی
    public void update(Category category) {
        List<Category> categories = loadAll();
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getId() == category.getId()) {
                categories.set(i, category);
                saveAll(categories);
                return;
            }
        }
    }

    // حذف دسته‌بندی با ID
    public void deleteById(int id) {
        List<Category> categories = loadAll();
        categories.removeIf(c -> c.getId() == id);
        saveAll(categories);
    }
}