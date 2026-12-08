package com.storesystem.controller;

import com.storesystem.model.Category;
import com.storesystem.service.CategoryService;
import com.storesystem.view.CategoryPanel;

import java.util.List;
import java.util.Optional;

public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController() {
        this.categoryService = new CategoryService();
    }
    public CategoryController(CategoryPanel categoryPanel) {
        this.categoryService = new CategoryService();
    }

    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    public boolean addCategory(String name) {
        return categoryService.addCategory(name);
    }

    public boolean updateCategory(int id, String newName) {
        return categoryService.updateCategory(id, newName);
    }

    public boolean deleteCategory(int id) {
        return categoryService.deleteCategory(id);
    }

    public Optional<Category> getCategoryById(int id) {
        return categoryService.getCategoryById(id);
    }

}