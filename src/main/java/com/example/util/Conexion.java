package com.example.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection getConexion() throws Exception {
        String url = "jdbc:oracle:thin:@//localhost:1521/orcl";
        String user = "system";
        String pass = "Tapiero123";

        return DriverManager.getConnection(url, user, pass);
    }
}   
