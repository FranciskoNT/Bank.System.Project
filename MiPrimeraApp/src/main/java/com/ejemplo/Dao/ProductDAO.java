package com.ejemplo.Dao;

//This class connect to the Database
import java.sql.Connection;
//This class represnts the errors in my Database
import java.sql.SQLException;
//This class prepares the queries to the Database
import java.sql.PreparedStatement;
//This class administrates the database results
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.ejemplo.DataBase.DataBaseConnect;
import com.ejemplo.Models.Product;

public class ProductDAO {
    
    public boolean insertProduct(Product product) {
        String query = "INSERT INTO productos (nombre, precio, cantidad) VALUES (?, ?, ?)";

        try {
            Connection connection = DataBaseConnect.connect();
            PreparedStatement statement = connection.prepareStatement(query);
            //Insert values into the query
            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getQuantity());
            //Execute the query and shows how many rows were affected
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting product: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM productos";

        try {
            Connection connection = DataBaseConnect.connect();
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Product product = new Product(
                    resultSet.getInt("id"),
                    resultSet.getString("nombre"),
                    resultSet.getDouble("precio"),
                    resultSet.getInt("cantidad")
                );
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving products: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("Retrieved products: " + products);
        return products;
    }

    public boolean updateProduct(Product product) {
        String query = "UPDATE productos SET nombre = ?, precio = ?, cantidad = ? WHERE id = ?";

        try {
            Connection connection = DataBaseConnect.connect();
            PreparedStatement statement = connection.prepareStatement(query);
            //Insert values into the query
            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setInt(3, product.getQuantity());
            statement.setInt(4, product.getId());
            //Execute the query and shows how many rows were affected
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating product: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteProduct(int productId) {
        String query = "DELETE FROM productos WHERE id = ?";

        try {
            Connection connection = DataBaseConnect.connect();
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, productId);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting product: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
