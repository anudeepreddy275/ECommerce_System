package com.ecommerce;

public class Product {

    // Product properties
    String productName;
    int productId;
    double price;

    // Constructor
    Product(String name, int id, double cost) {
        productName = name;
        productId = id;
        price = cost;
    }

    // Display product details
    void displayProduct() {
        System.out.println("Product Name: " + productName);
        System.out.println("Product ID: " + productId);
        System.out.println("Price: Rs. " + price);
    }
}



