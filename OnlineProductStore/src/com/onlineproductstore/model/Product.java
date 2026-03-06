package com.onlineproductstore.model;

public class Product {
    private int id;
    private String name;
    private String brand;
    private String category;
    private double price;
    private int quantity;
    private double rating;

    public Product() {}

    public Product(String name, String brand, String category, double price, int quantity, double rating) {
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.rating = rating;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + brand + " | " + category + " | " + price + " | Qty: " + quantity + " | ⭐ " + rating;
    }
}