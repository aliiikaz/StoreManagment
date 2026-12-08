package com.storesystem.model;

public class Category {
    private int id;
    private String name;

    // Constructor خالی
    public Category() {
    }

    // Constructor پرکن
    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters و Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}