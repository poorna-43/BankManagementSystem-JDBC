package com.bank.service;

import java.util.List;

import com.bank.dao.CustomerDAO;
import com.bank.model.Customer;

public class CustomerService {

    private CustomerDAO dao = new CustomerDAO();

    // Register Customer
    public boolean registerCustomer(Customer customer) {

        if (customer.getBalance() < 0) {
            System.out.println("Initial Balance cannot be negative.");
            return false;
        }

        return dao.registerCustomer(customer);
    }

    // View All Customers
    public List<Customer> getAllCustomers() {

        return dao.getAllCustomers();

    }

    // Search Customer
    public Customer getCustomerById(int customerId) {

        return dao.getCustomerById(customerId);

    }

    // Deposit
    public boolean deposit(int customerId, double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Amount.");

            return false;

        }

        return dao.deposit(customerId, amount);

    }

    // Withdraw
    public boolean withdraw(int customerId, double amount) {

        if (amount <= 0) {

            System.out.println("Invalid Amount.");

            return false;

        }

        double balance = dao.getBalance(customerId);

        if (balance == -1) {

            System.out.println("Customer Not Found.");

            return false;

        }

        if (balance < amount) {

            System.out.println("Insufficient Balance.");

            return false;

        }

        return dao.withdraw(customerId, amount);

    }

    // Transfer
    public boolean transferMoney(int fromId, int toId, double amount) {

        if (fromId == toId) {

            System.out.println("Sender and Receiver cannot be same.");

            return false;

        }

        if (amount <= 0) {

            System.out.println("Invalid Amount.");

            return false;

        }

        double senderBalance = dao.getBalance(fromId);

        if (senderBalance == -1) {

            System.out.println("Sender Not Found.");

            return false;

        }

        double receiverBalance = dao.getBalance(toId);

        if (receiverBalance == -1) {

            System.out.println("Receiver Not Found.");

            return false;

        }

        if (senderBalance < amount) {

            System.out.println("Insufficient Balance.");

            return false;

        }

        return dao.transferMoney(fromId, toId, amount);

    }

    // Update Customer
    public boolean updateCustomer(Customer customer) {

        return dao.updateCustomer(customer);

    }

    // Delete Customer
    public boolean deleteCustomer(int customerId) {

        return dao.deleteCustomer(customerId);

    }

}