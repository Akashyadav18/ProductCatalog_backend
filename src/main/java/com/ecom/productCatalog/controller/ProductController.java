package com.ecom.productCatalog.controller;

import com.ecom.productCatalog.model.Product;
import com.ecom.productCatalog.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
//@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProducts()
    {

        return productService.getAllProducts();
    }

    @GetMapping("/category/{CategoryId}")
    public List<Product> getAllProductsByCategory(@PathVariable Long CategoryId)
    {
        return productService.getProductByCategory(CategoryId);
    }

}
