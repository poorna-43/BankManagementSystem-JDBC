package com.bank.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bank.util.DBUtil;

public class UpdatableResultSetDemo {

    public static void main(String[] args) {

        String sql = "SELECT * FROM customers";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        sql,
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_UPDATABLE);
        ) {

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Old Balance : " + rs.getDouble("balance"));

                rs.updateDouble("balance", 99999);

                rs.updateRow();

                System.out.println("Balance Updated Successfully.");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}