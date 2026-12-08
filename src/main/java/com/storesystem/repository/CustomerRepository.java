package com.storesystem.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.storesystem.config.Constants;
import com.storesystem.model.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// ارث بری از BaseRepository برای استفاده از قابلیت‌های ذخیره و لود امن
public class CustomerRepository extends BaseRepository<Customer> {

    public CustomerRepository() {
        super(Constants.CUSTOMERS_FILE);
    }

    @Override
    protected TypeReference<List<Customer>> getTypeReference() {
        return new TypeReference<List<Customer>>() {};
    }

    public List<Customer> findAll() {
        return loadAll();
    }

    // پیدا کردن مشتری با شناسه متنی
    public Optional<Customer> findById(String id) {
        return loadAll().stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    // تولید خودکار شناسه به فرمت عکس شما (مثلا C0018)
    public void add(Customer customer) {
        List<Customer> customers = loadAll();
        int maxNumber = 0;

        for (Customer c : customers) {
            try {
                // استخراج عدد از داخل رشته (مثلا تبدیل C0017 به 17)
                String numPart = c.getId().replaceAll("[^0-9]", "");
                int num = Integer.parseInt(numPart);
                if (num > maxNumber) maxNumber = num;
            } catch (Exception e) {
                // اگر فرمت متفاوتی بود نادیده گرفته شود
            }
        }

        // ساخت شناسه جدید با فرمت استاندارد ۴ رقمی پد شده با صفر
        String newId = String.format("C%04d", maxNumber + 1);
        customer.setId(newId);

        // استفاده از متد save کلاس BaseRepository
        save(customer);
    }

    public Optional<Customer> findByMobile(String mobile) {
        return loadAll().stream()
                .filter(c -> c.getMobile().equals(mobile))
                .findFirst();
    }

    public List<Customer> findByName(String name) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : loadAll()) {
            if (c.getFullName().contains(name)) {
                result.add(c);
            }
        }
        return result;
    }

    public void update(Customer customer) {
        List<Customer> customers = loadAll();
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId().equals(customer.getId())) {
                customers.set(i, customer);
                saveAll(customers);
                return;
            }
        }
    }

    public void deleteById(String id) {
        List<Customer> customers = loadAll();
        customers.removeIf(c -> c.getId().equals(id));
        saveAll(customers);
    }
}