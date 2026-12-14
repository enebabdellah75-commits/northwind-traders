

package com.pluralsight;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.Scanner;

public class NorthwindTraders {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/northwind";
        String username = "root";
        String password = "yearup26";

        System.out.println("What do you want to do?");
        System.out.println("  1) Display all products");
        System.out.println("  2) Display all customers");
        System.out.println("  0) Exit");
        System.out.print("Select an option: ");

        int choice = scanner.nextInt();

        if (choice == 1) {

            String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM products";

            try (
                    Connection connection = DriverManager.getConnection(url, username, password);
                    Statement statement = connection.createStatement();
                    ResultSet results = statement.executeQuery(query)
            ) {
                while (results.next()) {
                    System.out.println("Product Id: " + results.getInt("ProductID"));
                    System.out.println("Name: " + results.getString("ProductName"));
                    System.out.println("Price: " + results.getBigDecimal("UnitPrice"));
                    System.out.println("Stock: " + results.getInt("UnitsInStock"));
                    System.out.println("-------------------------");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else if (choice == 2) {

            String query = "SELECT ContactName, CompanyName, City, Country, Phone FROM customers ORDER BY Country";

            try (
                    Connection connection = DriverManager.getConnection(url, username, password);
                    Statement statement = connection.createStatement();
                    ResultSet results = statement.executeQuery(query)
            ) {
                while (results.next()) {
                    System.out.println("Contact Name: " + results.getString("ContactName"));
                    System.out.println("Company Name: " + results.getString("CompanyName"));
                    System.out.println("City: " + results.getString("City"));
                    System.out.println("Country: " + results.getString("Country"));
                    System.out.println("Phone: " + results.getString("Phone"));
                    System.out.println("-------------------------");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else if (choice == 0) {
            System.out.println("Goodbye!");
        } else {
            System.out.println("Invalid option.");
        }

        scanner.close();
    }
}
