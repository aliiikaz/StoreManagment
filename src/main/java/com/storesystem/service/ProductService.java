package com.storesystem.service;

import com.storesystem.model.Product;
import com.storesystem.repository.ProductRepository;
import com.storesystem.util.ValidatorUtils;

import java.util.List;
import java.util.Optional;

public class ProductService {

    private ProductRepository repository = new ProductRepository();

    // افزودن محصول با اعتبارسنجی
    public boolean addProduct(String name, long price, int stock, int categoryId) {
        if (!ValidatorUtils.isValidName(name)) {
            System.err.println("✗ نام نامعتبر");
            return false;
        }
        if (!ValidatorUtils.isValidPrice(price)) {
            System.err.println("✗ قیمت باید مثبت باشد");
            return false;
        }
        if (!ValidatorUtils.isValidStock(stock)) {
            System.err.println("✗ موجودی نمی‌تواند منفی باشد");
            return false;
        }

        Product product = new Product(0, name, price, stock, categoryId);
        repository.add(product);
        return true;
    }

    // بروزرسانی محصول
    public boolean updateProduct(int code, String name, long price, int stock, int categoryId) {
        Optional<Product> product = repository.findByCode(code);
        if (product.isEmpty()) {
            System.err.println("✗ محصول پیدا نشد");
            return false;
        }

        product.get().setName(name);
        product.get().setPrice(price);
        product.get().setStock(stock);
        product.get().setCategoryId(categoryId);

        repository.update(product.get());
        return true;
    }

    // حذف محصول
    public boolean deleteProduct(int code) {
        Optional<Product> product = repository.findByCode(code);
        if (product.isEmpty()) {
            System.err.println("✗ محصول پیدا نشد");
            return false;
        }
        repository.deleteByCode(code);
        return true;
    }

    // دریافت تمام محصولات
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // اصلاح شد: استفاده از رفرنس ریپازیتوری به جای فراخوانی استاتیک خاطاآمیز
    public List<Product> findAll() {
        return repository.findAll();
    }

    // محصول‌های یک دسته
    public List<Product> getProductsByCategory(int categoryId) {
        return repository.findByCategory(categoryId);
    }

    // محصول با کد
    public Optional<Product> getProductByCode(int code) {
        return repository.findByCode(code);
    }

    // کاهش موجودی هنگام خرید
    public boolean decreaseStock(int code, int quantity) {
        Optional<Product> product = repository.findByCode(code);
        if (product.isEmpty()) {
            System.err.println("✗ محصول پیدا نشد");
            return false;
        }
        if (product.get().getStock() < quantity) {
            System.err.println("✗ موجودی کافی نیست");
            return false;
        }
        product.get().setStock(product.get().getStock() - quantity);
        repository.update(product.get());
        return true;
    }
}