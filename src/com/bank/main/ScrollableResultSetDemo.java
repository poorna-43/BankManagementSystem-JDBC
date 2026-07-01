package com.bank.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bank.util.DBUtil;

public class ScrollableResultSetDemo {

    public static void main(String[] args) {

        String sql = "SELECT * FROM customers";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        sql,
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_READ_ONLY);
        ) {

            ResultSet rs = ps.executeQuery();

            // First Row
            rs.first();
            System.out.println("First : " + rs.getString("name"));

            // Last Row
            rs.last();
            System.out.println("Last : " + rs.getString("name"));

            // Previous Row
            rs.previous();
            System.out.println("Previous : " + rs.getString("name"));

            // First Again
            rs.first();
            System.out.println("Again First : " + rs.getString("name"));

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}