package com.storesystem.service;

import com.storesystem.model.Customer;
import com.storesystem.repository.CustomerRepository;
import com.storesystem.util.ValidatorUtils;

import java.util.List;
import java.util.Optional;

public class CustomerService {

    private CustomerRepository repository = new CustomerRepository();

    // افزودن مشتری
    public boolean addCustomer(String firstName, String lastName, String mobile) {
        // بررسی نام
        if (!ValidatorUtils.isValidName(firstName)) {
            System.err.println("✗ نام نامعتبر");
            return false;
        }

        if (!ValidatorUtils.isValidName(lastName)) {
            System.err.println("✗ نام خانوادگی نامعتبر");
            return false;
        }

        // بررسی موبایل
        if (!ValidatorUtils.isValidIranMobile(mobile)) {
            System.err.println("✗ موبایل نامعتبر (قالب: 0912xxxxxxx)");
            return false;
        }

        // چک تکراری بودن موبایل
        if (repository.findByMobile(mobile).isPresent()) {
            System.err.println("✗ این موبایل قبلاً ثبت شده");
            return false;
        }

        // 🌟 اصلاح شد: پاس دادن رشته خالی "" به جای عدد 0 برای شناسه اولیه مشتری 🌟
        Customer customer = new Customer("", firstName, lastName, mobile);
        repository.add(customer);
        return true;
    }

    // بروزرسانی مشتری (اصلاح شد: تبدیل int id به String id)
    public boolean updateCustomer(String id, String firstName, String lastName, String mobile) {
        Optional<Customer> customer = repository.findById(id);

        if (customer.isEmpty()) {
            System.err.println("✗ مشتری پیدا نشد");
            return false;
        }

        // بررسی فیلدها
        if (!ValidatorUtils.isValidName(firstName) || !ValidatorUtils.isValidName(lastName)) {
            System.err.println("✗ نام نامعتبر");
            return false;
        }

        if (!ValidatorUtils.isValidIranMobile(mobile)) {
            System.err.println("✗ موبایل نامعتبر");
            return false;
        }

        // بروزرسانی داده‌ها
        customer.get().setFirstName(firstName);
        customer.get().setLastName(lastName);
        customer.get().setMobile(mobile);

        repository.update(customer.get());
        return true;
    }

    // حذف مشتری (اصلاح شد: تبدیل int id به String id)
    public boolean deleteCustomer(String id) {
        Optional<Customer> customer = repository.findById(id);

        if (customer.isEmpty()) {
            System.err.println("✗ مشتری پیدا نشد");
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    // دریافت تمام مشتریان
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    // مشتری با ID (اصلاح شد: تبدیل int id به String id)
    public Optional<Customer> getCustomerById(String id) {
        return repository.findById(id);
    }

    // مشتری با موبایل
    public Optional<Customer> getCustomerByMobile(String mobile) {
        return repository.findByMobile(mobile);
    }

    // جستجوی مشتری با نام
    public List<Customer> searchByName(String name) {
        return repository.findByName(name);
    }
}