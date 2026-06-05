package com.fdpfatima.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {

    private static final String URL =
        "jdbc:mysql://localhost:3306/fdpfatima";

    private static final String USER = "root";

    private static final String PASS = "";

    public static Connection conectar() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                URL,
                USER,
                PASS
            );

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}