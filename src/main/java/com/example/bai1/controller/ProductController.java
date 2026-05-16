package com.example.bai1.controller;


import com.example.bai1.model.Product;
import com.example.bai1.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService = new ProductService();

    @GetMapping("/hot")
    public List<Product> getHotProducts() {
        return productService.getHotProducts();
    }
}
