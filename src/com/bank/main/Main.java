package com.bank.main;

import java.util.Scanner;

import com.bank.view.CustomerView;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CustomerView view = new CustomerView();

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("       BANK MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Register Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7. Update Customer");
            System.out.println("8. Delete Customer");
            System.out.println("9. Exit");
            System.out.print("\nEnter Your Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    view.registerCustomer();
                    break;

                case 2:
                    view.viewCustomers();
                    break;

                case 3:
                    view.searchCustomer();
                    break;

                case 4:
                    view.deposit();
                    break;

                case 5:
                    view.withdraw();
                    break;

                case 6:
                    view.transferMoney();
                    break;

                case 7:
                    view.updateCustomer();
                    break;

                case 8:
                    view.deleteCustomer();
                    break;

                case 9:
                    System.out.println("\n=========================================\r\n"
                    		+ "Thank you for using\r\n"
                    		+ "Bank Management System\r\n"
                    		+ "\r\n"
                    		+ "Developed using\r\n"
                    		+ "Java + JDBC + MySQL\r\n"
                    		+ "=========================================");
                    break;

                default:
                    System.out.println("\nInvalid Choice!");

            }

        } while (choice != 9);

        sc.close();

    }

}