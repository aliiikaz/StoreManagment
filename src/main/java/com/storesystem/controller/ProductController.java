package com.storesystem.controller;

import com.storesystem.model.Product;
import com.storesystem.service.ProductService;

import java.util.List;
import java.util.Optional;

public class ProductController {

    private final ProductService productService;

    public ProductController() {
        this.productService = new ProductService();
    }

    /**
     * دریافت لیست تمامی محصولات موجود در سیستم
     */
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    /**
     * افزودن یک محصول جدید به همراه اعتبارسنجی لایه سرویس
     */
    public boolean addProduct(String name, long price, int stock, int categoryId) {
        return productService.addProduct(name, price, stock, categoryId);
    }

    /**
     * ویرایش اطلاعات یک محصول موجود با استفاده از کد محصول
     */
    public boolean updateProduct(int code, String name, long price, int stock, int categoryId) {
        return productService.updateProduct(code, name, price, stock, categoryId);
    }

    /**
     * حذف محصول از سیستم بر اساس کد اختصاصی آن
     */
    public boolean deleteProduct(int code) {
        return productService.deleteProduct(code);
    }

    /**
     * پیدا کردن یک محصول خاص بر اساس کد آن
     */
    public Optional<Product> getProductByCode(int code) {
        return productService.getProductByCode(code);
    }

    /**
     * دریافت لیست محصولات متعلق به یک دسته‌بندی خاص
     */
    public List<Product> getProductsByCategory(int categoryId) {
        return productService.getProductsByCategory(categoryId);
    }
}