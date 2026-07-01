package com.bank.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.bank.model.Customer;
import com.bank.util.DBUtil;

public class CustomerDAO {

    // Register Customer
    public boolean registerCustomer(Customer customer) {

        String sql = "INSERT INTO customers(name,phone,email,balance) VALUES(?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setDouble(4, customer.getBalance());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // View All Customers
    public List<Customer> getAllCustomers() {

        List<Customer> list = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Customer customer = new Customer();

                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setName(rs.getString("name"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customer.setBalance(rs.getDouble("balance"));

                list.add(customer);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search Customer
    public Customer getCustomerById(int customerId) {

        String sql = "SELECT * FROM customers WHERE customer_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Customer customer = new Customer();

                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setName(rs.getString("name"));
                customer.setPhone(rs.getString("phone"));
                customer.setEmail(rs.getString("email"));
                customer.setBalance(rs.getDouble("balance"));

                return customer;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Deposit
    public boolean deposit(int customerId, double amount) {

        String sql = "UPDATE customers SET balance = balance + ? WHERE customer_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, customerId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Withdraw
    public boolean withdraw(int customerId, double amount) {

        String sql = "UPDATE customers SET balance = balance - ? WHERE customer_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, customerId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Balance
    public double getBalance(int customerId) {

        String sql = "SELECT balance FROM customers WHERE customer_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    // Transfer Money (Transaction)
    public boolean transferMoney(int fromId, int toId, double amount) {

        Connection con = null;

        try {

            con = DBUtil.getConnection();

            con.setAutoCommit(false);

            String withdrawSql =
                    "UPDATE customers SET balance = balance - ? WHERE customer_id=?";

            String depositSql =
                    "UPDATE customers SET balance = balance + ? WHERE customer_id=?";

            PreparedStatement withdrawPS = con.prepareStatement(withdrawSql);
            PreparedStatement depositPS = con.prepareStatement(depositSql);

            withdrawPS.setDouble(1, amount);
            withdrawPS.setInt(2, fromId);
            withdrawPS.executeUpdate();

            depositPS.setDouble(1, amount);
            depositPS.setInt(2, toId);
            depositPS.executeUpdate();

            con.commit();

            return true;

        } catch (Exception e) {

            try {
                if (con != null)
                    con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        return false;
    }

    // Update Customer
    public boolean updateCustomer(Customer customer) {

        String sql =
                "UPDATE customers SET name=?, phone=?, email=? WHERE customer_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setInt(4, customer.getCustomerId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Customer
    public boolean deleteCustomer(int customerId) {

        String sql = "DELETE FROM customers WHERE customer_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}