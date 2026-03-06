package com.onlineproductstore.app;

import java.util.List;
import java.util.Scanner;
import com.onlineproductstore.model.Product;
import com.onlineproductstore.dao.ProductDAO;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        int choice;

        System.out.println("====================================");
        System.out.println("   🛒 Welcome to Online Product Store");
        System.out.println("====================================");

        do {
            System.out.println("\n---------- MENU ----------");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product Price");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct(sc, dao);
                    break;
                case 2:
                    viewAllProducts(dao);
                    break;
                case 3:
                    updateProduct(sc, dao);
                    break;
                case 4:
                    deleteProduct(sc, dao);
                    break;
                case 5:
                    System.out.println("👋 Exiting... Thank you!");
                    break;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    private static void addProduct(Scanner sc, ProductDAO dao) {
        sc.nextLine(); // consume newline
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        System.out.print("Enter brand: ");
        String brand = sc.nextLine();
        System.out.print("Enter category: ");
        String category = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Enter rating: ");
        double rating = sc.nextDouble();

        Product p = new Product(name, brand, category, price, quantity, rating);
        if (dao.addProduct(p)) {
            System.out.println("✅ Product added successfully!");
        } else {
            System.out.println("❌ Failed to add product.");
        }
    }

    private static void viewAllProducts(ProductDAO dao) {
        List<Product> products = dao.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("⚠️ No products found.");
            return;
        }
        System.out.println("\n---- Product List ----");
        for (Product p : products) {
            System.out.println(p.toString());
        }
    }

    private static void updateProduct(Scanner sc, ProductDAO dao) {
        System.out.print("Enter product ID to update: ");
        int id = sc.nextInt();
        System.out.print("Enter new price: ");
        double newPrice = sc.nextDouble();

        if (dao.updateProductPrice(id, newPrice)) {
            System.out.println("✅ Product updated successfully!");
        } else {
            System.out.println("❌ Product not found or update failed.");
        }
    }

    private static void deleteProduct(Scanner sc, ProductDAO dao) {
        System.out.print("Enter product ID to delete: ");
        int id = sc.nextInt();

        if (dao.deleteProduct(id)) {
            System.out.println("🗑️ Product deleted successfully!");
        } else {
            System.out.println("❌ Product not found or deletion failed.");
        }
    }
}