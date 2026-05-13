package com.bookstore.controller;

import com.bookstore.model.CartItem;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController

@CrossOrigin("*")

public class CartController {

    List<CartItem> cart = new ArrayList<>();


   

    @PostMapping("/cart")

    public String addToCart(
            @RequestBody CartItem item
    ) {

        cart.add(item);

        return "Book added to cart";

    }


 
    @GetMapping("/cart")

    public List<CartItem> getCart() {

        return cart;

    }


  

    @DeleteMapping("/cart/{id}")

    public String removeFromCart(
            @PathVariable int id
    ) {

        cart.removeIf(item -> item.getId() == id);

        return "Book removed";

    }
    @PostMapping("/checkout")

public String checkout() {

    cart.clear();

    return "Order placed successfully!";

}

}