package com.onlineproductstore.dao;

import java.sql.*;
import java.util.*;
import com.onlineproductstore.model.Product;
import com.onlineproductstore.util.DBConnection;

public class ProductDAO {

    // ➕ Add new product
    public boolean addProduct(Product product) {
        String sql = "INSERT INTO products (name, brand, category, price, quantity, rating) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getBrand());
            ps.setString(3, product.getCategory());
            ps.setDouble(4, product.getPrice());
            ps.setInt(5, product.getQuantity());
            ps.setDouble(6, product.getRating());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error adding product: " + e.getMessage());
        }
        return false;
    }

    // 👀 View all products
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Product p = new Product(
                    rs.getString("name"),
                    rs.getString("brand"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"),
                    rs.getDouble("rating")
                );
                p.setId(rs.getInt("id"));
                list.add(p);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching products: " + e.getMessage());
        }
        return list;
    }

    // ✏️ Update product price
    public boolean updateProductPrice(int id, double newPrice) {
        String sql = "UPDATE products SET price = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newPrice);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error updating product: " + e.getMessage());
        }
        return false;
    }

    // 🗑️ Delete product by ID
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error deleting product: " + e.getMessage());
        }
        return false;
    }
}