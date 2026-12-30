package se.apiva;

import java.sql.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("Startar projekt: Databaser Dag 2");

        try (Connection conn = Database.getConnection()) {

            /*

                I exemplet har vi hårdkodat namnet på företaget och statusen
                men det kan vi fråga användaren om så blir det ett levande register.

             */

            // Spara data (fråga som inte returnerar någon data)
            createAccount(conn, "Statoil", "Prospect");

            // Hämta data (fråga som returnerar data)
            findAccountByName(conn, "Statoil");

        } catch (SQLException e) {
            Database.printSQLException(e);
        }

    }

    private static void createAccount(Connection conn, String name, String status) throws SQLException {
        String sql = "INSERT INTO Accounts (name,status) VALUES (?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, name);
            ps.setString(2, status);
            int numberOfRows = ps.executeUpdate();  // INSERT, UPDATE, DETELE, CREATE, ALTER
            System.out.println("\n\nINSERT påverkade " + numberOfRows + " rad(er)");

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if(rs.next()) {
                    int newId = rs.getInt(1);
                    System.out.println("Accountet fick id " + newId);
                }
            }
        }

    }

    private static void findAccountByName(Connection conn, String name) throws SQLException {
        String sql = "SELECT * FROM Accounts WHERE name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {        // SELECT, DESCRIBE, SHOW...
                System.out.println("\n\nKontakter som matchar " + name);
                System.out.println("-----------------------------------");
                while(rs.next()) {
                    System.out.println("Namn: " + rs.getString("name"));
                    System.out.println("Status: " + rs.getString("status"));
                    System.out.println("Id: " + rs.getLong("id"));
                }
            }
        }
    }


}
