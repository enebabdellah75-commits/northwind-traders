


package com.pluralsight;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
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
        System.out.println("  3) Display all categories");
        System.out.println("  0) Exit");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine();

        if (choice.equals("1")) {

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

        } else if (choice.equals("2")) {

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

        } else if (choice.equals("3")) {

            String categoryQuery = "SELECT CategoryID, CategoryName FROM categories ORDER BY CategoryID";

            try (
                    Connection connection = DriverManager.getConnection(url, username, password);
                    Statement statement = connection.createStatement();
                    ResultSet results = statement.executeQuery(categoryQuery)
            ) {
                System.out.println("\nCategories:");

                while (results.next()) {
                    System.out.println(
                            results.getInt("CategoryID") + " - " +
                                    results.getString("CategoryName")
                    );
                }

                System.out.print("\nEnter a category ID: ");
                String categoryId = scanner.nextLine().trim();

                if (categoryId.matches("\\d+")) {

                    String productQuery = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock " +
                            "FROM products WHERE CategoryID = ?";

                    try (PreparedStatement preparedStatement =
                                 connection.prepareStatement(productQuery)) {

                        preparedStatement.setInt(1, Integer.parseInt(categoryId));

                        try (ResultSet productResults = preparedStatement.executeQuery()) {

                            boolean found = false;

                            while (productResults.next()) {
                                found = true;

                                System.out.println("Product Id: " +
                                        productResults.getInt("ProductID"));
                                System.out.println("Name: " +
                                        productResults.getString("ProductName"));
                                System.out.println("Price: " +
                                        productResults.getBigDecimal("UnitPrice"));
                                System.out.println("Stock: " +
                                        productResults.getInt("UnitsInStock"));
                                System.out.println("-------------------------");
                            }

                            if (!found) {
                                System.out.println("No products found for this category.");
                            }
                        }
                    }

                } else {
                    System.out.println("Invalid category ID.");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.out.println("Invalid category ID.");
            }

        } else if (choice.equals("0")) {

            System.out.println("Goodbye!");

        } else {

            System.out.println("Invalid option.");
        }

        scanner.close();
    }
}
