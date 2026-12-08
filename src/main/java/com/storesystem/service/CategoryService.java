package com.storesystem.service;

import com.storesystem.model.Category;
import com.storesystem.repository.CategoryRepository;
import com.storesystem.util.ValidatorUtils;

import java.util.List;
import java.util.Optional;

public class CategoryService {

    private CategoryRepository repository = new CategoryRepository();

    public boolean addCategory(String name) {
        if (!ValidatorUtils.isValidName(name)) {
            return false;
        }

        Category category = new Category(0, name);
        repository.add(category);
        return true;
    }

    public boolean updateCategory(int id, String newName) {
        Optional<Category> category = repository.findById(id);

        if (category.isEmpty()) {
            return false;
        }

        category.get().setName(newName);
        repository.update(category.get());
        return true;
    }

    public boolean deleteCategory(int id) {
        Optional<Category> category = repository.findById(id);

        if (category.isEmpty()) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    public Optional<Category> getCategoryById(int id) {
        return repository.findById(id);
    }
}