package com.amazon_tracker;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class AmazonTrackerController {

    // Home page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Reviews page
    @GetMapping("/reviews")
    public String reviews(Model model) {
        // Sample data (replace with real data from your service)
        List<Review> reviews = Arrays.asList(
            new Review("Product A", 4.5, "Great product!", "John Doe"),
            new Review("Product B", 3.8, "Good but could be better.", "Jane Smith")
        );
        model.addAttribute("reviews", reviews);
        return "reviews";
    }

    // Orders page
    @GetMapping("/orders")
    public String orders(Model model) {
        // Sample data (replace with real data from your service)
        List<Order> orders = Arrays.asList(
            new Order("123", "Product A", 99.99, "2025-10-27", "Delivered"),
            new Order("124", "Product B", 49.99, "2025-10-26", "Shipped")
        );
        model.addAttribute("orders", orders);
        return "orders";
    }

    // Recommendations page
    @GetMapping("/recommendations")
    public String recommendations(Model model) {
        // Sample data (replace with real data from your service)
        List<Product> recommendations = Arrays.asList(
            new Product("Product A", 99.99, "High-quality item", "https://amazon.com/productA"),
            new Product("Product B", 49.99, "Budget-friendly option", "https://amazon.com/productB")
        );
        model.addAttribute("recommendations", recommendations);
        return "recommendations";
    }
}

// Sample classes for data (replace with your actual models)
class Review {
    private String productName;
    private double rating;
    private String comment;
    private String reviewerName;

    public Review(String productName, double rating, String comment, String reviewerName) {
        this.productName = productName;
        this.rating = rating;
        this.comment = comment;
        this.reviewerName = reviewerName;
    }

    // Getters
    public String getProductName() { return productName; }
    public double getRating() { return rating; }
    public String getComment() { return comment; }
    public String getReviewerName() { return reviewerName; }
}

class Order {
    private String orderId;
    private String productName;
    private double price;
    private String orderDate;
    private String status;

    public Order(String orderId, String productName, double price, String orderDate, String status) {
        this.orderId = orderId;
        this.productName = productName;
        this.price = price;
        this.orderDate = orderDate;
        this.status = status;
    }

    // Getters
    public String getOrderId() { return orderId; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
    public String getOrderDate() { return orderDate; }
    public String getStatus() { return status; }
}

class Product {
    private String name;
    private double price;
    private String description;
    private String link;

    public Product(String name, double price, String description, String link) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.link = link;
    }

    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public String getLink() { return link; }
}