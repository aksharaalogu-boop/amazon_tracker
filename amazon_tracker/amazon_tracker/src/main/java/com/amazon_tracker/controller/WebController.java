package com.amazon_tracker.controller;

import com.amazon_tracker.model.*;
import com.amazon_tracker.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {
    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@Valid User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return "signup";
        }
        try {
            userService.createUser(user);
            return "redirect:/login";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Email already exists");
            return "signup";
        }
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @GetMapping("/add-product")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/add-product")
    public String addProduct(@Valid Product product, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return "add-product";
        }
        try {
            productService.createProduct(product);
            return "redirect:/products";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add product: " + e.getMessage());
            return "add-product";
        }
    }

    @GetMapping("/products")
    public String getProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products";
    }

    @GetMapping("/add-order")
    public String showAddOrderForm(Model model) {
        model.addAttribute("order", new Order());
        return "add-order";
    }

    @PostMapping("/add-order")
    public String addOrder(@RequestParam Long userId, @RequestParam Long productId,
                           @RequestParam Integer quantity, Model model) {
        try {
            Order order = new Order();
            order.setUser(userService.getUserById(userId));
            order.setProduct(productService.getProductById(productId));
            order.setQuantity(quantity);
            orderService.createOrder(order);
            return "redirect:/products";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to place order: " + e.getMessage());
            return "add-order";
        }
    }

    @GetMapping("/add-review")
    public String showAddReviewForm(Model model) {
        model.addAttribute("review", new Review());
        return "add-review";
    }

    @PostMapping("/add-review")
    public String addReview(@RequestParam Long userId, @RequestParam Long productId,
                            @RequestParam Integer rating, @RequestParam(required = false) String comment,
                            Model model) {
        try {
            Review review = new Review();
            review.setUser(userService.getUserById(userId));
            review.setProduct(productService.getProductById(productId));
            review.setRating(rating);
            review.setComment(comment);
            reviewService.createReview(review);
            return "redirect:/products";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add review: " + e.getMessage());
            return "add-review";
        }
    }

    @GetMapping("/add-recommendation")
    public String showAddRecommendationForm(Model model) {
        model.addAttribute("recommendation", new Recommendation());
        return "add-recommendation";
    }

    @PostMapping("/add-recommendation")
    public String addRecommendation(@RequestParam Long userId, @RequestParam Long productId, Model model) {
        try {
            Recommendation recommendation = new Recommendation();
            recommendation.setUser(userService.getUserById(userId));
            recommendation.setProduct(productService.getProductById(productId));
            recommendationService.createRecommendation(recommendation);
            return "redirect:/products";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add recommendation: " + e.getMessage());
            return "add-recommendation";
        }
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }
}