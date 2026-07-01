package com.bank.model;

public class Customer {

    private int customerId;
    private String name;
    private String phone;
    private String email;
    private double balance;

    public Customer() {
    }

    public Customer(String name, String phone, String email, double balance) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.balance = balance;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

}