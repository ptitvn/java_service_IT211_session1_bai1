package com.example.bai1.service;



import com.example.bai1.model.Product;

import java.util.Arrays;
import java.util.List;

public class ProductService {
    public List<Product> getHotProducts() {
        return Arrays.asList(
                new Product("HP001", "Áo thun 'Code is Life'", 199000),
                new Product("HP002", "Móc khóa 'Bug Free'", 99000)
        );
    }
}
