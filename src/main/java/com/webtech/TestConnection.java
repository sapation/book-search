package com.webtech;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class TestConnection {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/library";
        String user = "admin";
        String password = "admin123";

        try {
            System.out.println("CONNECTING TO: " + url);
            Connection conn = DriverManager.getConnection(url, user, password);
            ResultSet rs = conn.createStatement().executeQuery("SELECT inet_server_addr(), inet_server_port(), current_user");

            System.out.println("CONNECTED SUCCESSFULLY");

            conn.close();
            while (rs.next()) {
                System.out.println(
                    rs.getString(1) + ":" +
                    rs.getInt(2) + " user=" +
                    rs.getString(3)
                );
            }
            // Class.forName("org.postgresql.Driver");

            // Connection conn = DriverManager.getConnection(url, user, password);

            // System.out.println("Connected successfully!");

            // conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
