package com.bank.main;

import java.sql.Connection;
import java.sql.DatabaseMetaData;

import com.bank.util.DBUtil;

public class DatabaseMetaDataDemo {

    public static void main(String[] args) {

        try (Connection con = DBUtil.getConnection()) {

            DatabaseMetaData meta = con.getMetaData();

            System.out.println("Database Name : " + meta.getDatabaseProductName());
            System.out.println("Database Version : " + meta.getDatabaseProductVersion());

            System.out.println("Driver Name : " + meta.getDriverName());
            System.out.println("Driver Version : " + meta.getDriverVersion());

            System.out.println("JDBC Version : " + meta.getJDBCMajorVersion() + "." +
                               meta.getJDBCMinorVersion());

            System.out.println("URL : " + meta.getURL());

            System.out.println("User : " + meta.getUserName());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}