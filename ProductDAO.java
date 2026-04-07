/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.dao;

/**
 *
 * @author Hp
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.lab.model.Product;

public class ProductDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3306/CSM3023";
    private String jdbcUsername = "root";
    private String jdbcPassword = "Y050605@"; 

    // SQL Queries
    private static final String INSERT_PRODUCT =
            "INSERT INTO products (name, category, price, quantity) VALUES (?, ?, ?, ?)";

    private static final String SELECT_ALL_PRODUCTS =
            "SELECT * FROM products";

    private static final String DELETE_PRODUCT =
            "DELETE FROM products WHERE id = ?";

    private static final String UPDATE_PRODUCT =
            "UPDATE products SET name=?, category=?, price=?, quantity=? WHERE id=?";

    // Get Database Connection
    protected Connection getConnection() throws SQLException {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load driver
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    // INSERT
    public void insertProduct(Product product) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_PRODUCT)) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getCategory());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getQuantity());

            statement.executeUpdate();
        }
    }

    // SELECT ALL
    public List<Product> selectAllProducts() throws SQLException {
        List<Product> products = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_ALL_PRODUCTS);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String category = rs.getString("category");
                double price = rs.getDouble("price");
                int quantity = rs.getInt("quantity");

                products.add(new Product(id, name, category, price, quantity));
            }
        }

        return products;
    }

    // DELETE
    public void deleteProduct(int id) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_PRODUCT)) {

            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    //  UPDATE
    public void updateProduct(Product product) throws SQLException {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_PRODUCT)) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getCategory());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getQuantity());
            statement.setInt(5, product.getId());

            statement.executeUpdate();
        }
    }
}
