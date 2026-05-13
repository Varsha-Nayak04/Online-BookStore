package com.bookstore.model;

public class CartItem {

    private int id;

    private String title;

    private double price;

    private int quantity;


    public CartItem(
            int id,
            String title,
            double price,
            int quantity
    ) {

        this.id = id;
        this.title = title;
        this.price = price;
        this.quantity = quantity;

    }


    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

}