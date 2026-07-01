package com.bank.view;

import java.util.List;
import java.util.Scanner;

import com.bank.model.Customer;
import com.bank.service.CustomerService;

public class CustomerView {

    private Scanner sc = new Scanner(System.in);
    private CustomerService service = new CustomerService();

    // Register Customer
    public void registerCustomer() {

        System.out.println("\n========== REGISTER CUSTOMER ==========");

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Phone : ");
        String phone = sc.nextLine();
        if (!phone.matches("\\d{10}")) {

            System.out.println("Phone number must contain exactly 10 digits.");

            return;
        }

        System.out.print("Enter Email : ");
        String email = sc.nextLine();
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {

            System.out.println("Invalid Email.");

            return;
        }

        System.out.print("Enter Initial Balance : ");
        double balance = sc.nextDouble();
        if (balance < 0) {

            System.out.println("Balance cannot be negative.");

            return;

        }
        sc.nextLine();

        Customer customer = new Customer(name, phone, email, balance);

        if (service.registerCustomer(customer))
            System.out.println("\nCustomer Registered Successfully.");
        else
            System.out.println("\nRegistration Failed.");

    }

    // View Customers
    public void viewCustomers() {

        List<Customer> customers = service.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("\nNo Customers Found.");
            return;
        }

        System.out.println("\n================================================================================================");
        System.out.printf("%-5s %-20s %-15s %-30s %-10s%n",
                "ID", "NAME", "PHONE", "EMAIL", "BALANCE");
        System.out.println("================================================================================================");

        for (Customer c : customers) {

            System.out.printf("%-5d %-20s %-15s %-30s %-10.2f%n",
                    c.getCustomerId(),
                    c.getName(),
                    c.getPhone(),
                    c.getEmail(),
                    c.getBalance());

        }

        System.out.println("================================================================================================");

    }

    // Search Customer
    public void searchCustomer() {

        System.out.print("\nEnter Customer ID : ");

        int id = sc.nextInt();
        sc.nextLine();

        Customer customer = service.getCustomerById(id);

        if (customer == null) {

            System.out.println("Customer Not Found.");
            return;

        }

        System.out.println("\n========== CUSTOMER DETAILS ==========");

        System.out.println("ID      : " + customer.getCustomerId());
        System.out.println("Name    : " + customer.getName());
        System.out.println("Phone   : " + customer.getPhone());
        System.out.println("Email   : " + customer.getEmail());
        System.out.println("Balance : " + customer.getBalance());

    }

    // Deposit
    public void deposit() {

        System.out.print("\nEnter Customer ID : ");
        int id = sc.nextInt();

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (service.deposit(id, amount))
            System.out.println("Amount Deposited Successfully.");
        else
            System.out.println("Deposit Failed.");

    }

    // Withdraw
    public void withdraw() {

        System.out.print("\nEnter Customer ID : ");
        int id = sc.nextInt();

        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (service.withdraw(id, amount))
            System.out.println("Withdrawal Successful.");
        else
            System.out.println("Withdrawal Failed.");

    }

    // Transfer
    public void transferMoney() {

        System.out.print("\nFrom Customer ID : ");
        int fromId = sc.nextInt();

        System.out.print("To Customer ID : ");
        int toId = sc.nextInt();

        System.out.print("Amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();

        if (service.transferMoney(fromId, toId, amount))
            System.out.println("Transfer Successful.");
        else
            System.out.println("Transfer Failed.");

    }

    // Update Customer
    public void updateCustomer() {

        System.out.print("\nEnter Customer ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name : ");
        String name = sc.nextLine();

        System.out.print("Enter New Phone : ");
        String phone = sc.nextLine();

        System.out.print("Enter New Email : ");
        String email = sc.nextLine();

        Customer customer = new Customer();

        customer.setCustomerId(id);
        customer.setName(name);
        customer.setPhone(phone);
        customer.setEmail(email);

        if (service.updateCustomer(customer))
            System.out.println("Customer Updated Successfully.");
        else
            System.out.println("Update Failed.");

    }

    // Delete Customer
    public void deleteCustomer() {

        System.out.print("\nEnter Customer ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        if (service.deleteCustomer(id))
            System.out.println("Customer Deleted Successfully.");
        else
            System.out.println("Delete Failed.");

    }

}