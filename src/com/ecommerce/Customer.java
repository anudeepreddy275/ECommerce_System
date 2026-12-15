package com.ecommerce;

public class Customer {

    private String customerName;
    private int customerId;
    private String email;

    // Constructor
    public Customer(String name, int id, String mail) {
        this.customerName = name;
        this.customerId = id;
        this.email = mail;
    }
    public String getCustomerName() {
        return customerName;
    }
    public int getCustomerId() {
        return customerId;
    }
    public String getEmail() {
        return email;
    }

    // Display customer details
    void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Email: " + email);
    }
}


