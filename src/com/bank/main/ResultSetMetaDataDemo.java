package com.bank.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import com.bank.util.DBUtil;

public class ResultSetMetaDataDemo {

    public static void main(String[] args) {

        String sql = "SELECT * FROM customers";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {

            ResultSetMetaData meta = rs.getMetaData();

            System.out.println("Column Count : " + meta.getColumnCount());

            for (int i = 1; i <= meta.getColumnCount(); i++) {

                System.out.println("----------------------------");
                System.out.println("Column " + i);
                System.out.println("Name      : " + meta.getColumnName(i));
                System.out.println("Type      : " + meta.getColumnTypeName(i));
                System.out.println("Java Type : " + meta.getColumnClassName(i));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}