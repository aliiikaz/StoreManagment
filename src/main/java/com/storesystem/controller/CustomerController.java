package com.storesystem.controller;

import com.storesystem.model.Customer;
import com.storesystem.service.CustomerService;

import java.util.List;
import java.util.Optional;

public class CustomerController {

    private final CustomerService customerService;

    public CustomerController() {
        // اتصال استاندارد کنترلر به لایه خدمات (Service)
        this.customerService = new CustomerService();
    }

    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    public boolean addCustomer(String firstName, String lastName, String mobile) {
        return customerService.addCustomer(firstName, lastName, mobile);
    }

    public boolean updateCustomer(String id, String firstName, String lastName, String mobile) {
        return customerService.updateCustomer(id, firstName, lastName, mobile);
    }

    public boolean deleteCustomer(String id) {
        return customerService.deleteCustomer(id);
    }

    public Optional<Customer> searchCustomerByMobile(String mobile) {
        return customerService.getCustomerByMobile(mobile);
    }
}