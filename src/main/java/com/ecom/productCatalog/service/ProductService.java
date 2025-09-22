package com.ecom.productCatalog.service;

import com.ecom.productCatalog.model.Product;

import java.util.List;

public interface ProductService
{
    public List<Product> getAllProducts();

    public List<Product> getProductByCategory(Long categoryId);
}
