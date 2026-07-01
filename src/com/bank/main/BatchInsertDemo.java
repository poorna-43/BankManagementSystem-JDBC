package com.bank.main;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bank.util.DBUtil;

public class BatchInsertDemo {

    public static void main(String[] args) {

        String sql = """
                INSERT INTO customers(name, phone, email, balance)
                VALUES(?,?,?,?)
                """;

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            // Customer 1
            ps.setString(1, "Rohit");
            ps.setString(2, "9000000001");
            ps.setString(3, "rohit@gmail.com");
            ps.setDouble(4, 5000);
            ps.addBatch();

            // Customer 2
            ps.setString(1, "Virat");
            ps.setString(2, "9000000002");
            ps.setString(3, "virat@gmail.com");
            ps.setDouble(4, 8000);
            ps.addBatch();

            // Customer 3
            ps.setString(1, "Dhoni");
            ps.setString(2, "9000000003");
            ps.setString(3, "dhoni@gmail.com");
            ps.setDouble(4, 12000);
            ps.addBatch();

            int[] result = ps.executeBatch();

            System.out.println(result.length + " Customers Inserted Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}