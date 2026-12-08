package com.storesystem.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseRepository<T> {

    protected ObjectMapper objectMapper;
    protected String filePath;

    public BaseRepository(String filePath) {
        this.filePath = filePath;
        this.objectMapper = new ObjectMapper();
    }

    /**
     * تمام داده‌ها را از JSON فایل بارگذار کنید
     */
    public List<T> loadAll() {
        try {
            File file = new File(filePath);
            if (!file.exists() || file.length() == 0) {
                return new ArrayList<>();
            }

            return objectMapper.readValue(file, getTypeReference());
        } catch (IOException e) {
            System.err.println("❌ خطا در بارگذاری: " + filePath);
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * تمام داده‌ها را در JSON فایل ذخیره کنید
     */
    public void saveAll(List<T> data) {
        try {
            File file = new File(filePath);
            file.getParentFile().mkdirs(); // ایجاد پوشه اگر وجود ندارد
            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, data);
            System.out.println("✓ داده‌ها ذخیره شدند: " + filePath);
        } catch (IOException e) {
            System.err.println("❌ خطا در ذخیره: " + filePath);
            e.printStackTrace();
        }
    }

    /**
     * یک شیء را به لیست اضافه کن و ذخیره کن
     */
    public void save(T entity) {
        List<T> data = loadAll();
        data.add(entity);
        saveAll(data);
    }

    /**
     * تمام داده‌ها را پاک کنید
     */
    public void clear() {
        saveAll(new ArrayList<>());
    }

    /**
     * نوع داده را برای Jackson تعریف کنید
     * (هر subclass باید این متد رو override کند)
     */
    protected abstract TypeReference<List<T>> getTypeReference();
}