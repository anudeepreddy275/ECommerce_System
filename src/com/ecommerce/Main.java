package com.ecommerce;

public class Main {

    public static void main(String[] args) {

        // Creating Product objects
        Product p1 = new Product("Laptop", 101, 55000);
        Product p2 = new Product("Mobile", 102, 20000);

        // Creating Customer object
        Customer c1 = new Customer(
            "Rahul", 1, "rahul@gmail.com"
        );

        System.out.println("===== E-COMMERCE SYSTEM =====");

        System.out.println("\n--- Product Details ---");
        p1.displayProduct();
        System.out.println();
        p2.displayProduct();

        System.out.println("\n--- Customer Details ---");
        c1.displayCustomer();
    }
}
