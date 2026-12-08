package com.storesystem.model;

public class Customer {
    private String id; // تغییر از int به String برای پشتیبانی از قالب C0001
    private String firstName;
    private String lastName;
    private String mobile;

    // سازنده خالی برای کارکرد صحیح Jackson JSON
    public Customer() {
    }

    public Customer(String id, String firstName, String lastName, String mobile) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mobile = mobile;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getFullName() {
        return firstName + " " + lastName;
    }
}