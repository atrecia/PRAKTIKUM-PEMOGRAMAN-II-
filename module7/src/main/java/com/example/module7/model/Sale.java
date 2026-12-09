package com.example.module7.model;

import java.time.LocalDate;

public class Sale {
    private int saleId;
    private int customerId;
    private int bookId;
    private int quantity;
    private double totalPrice;
    private LocalDate saleDate;

    private String customerName;
    private String bookTitle;

    public Sale() {}

    public Sale(int saleId, int customerId, int bookId, int quantity, double totalPrice, LocalDate saleDate, String customerName, String bookTitle) {
        this.saleId = saleId;
        this.customerId = customerId;
        this.bookId = bookId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.saleDate = saleDate;
        this.customerName = customerName;
        this.bookTitle = bookTitle;
    }

    public int getSaleId() { return saleId; }
    public void setSaleId(int saleId) { this.saleId = saleId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public LocalDate getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDate saleDate) { this.saleDate = saleDate; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
}