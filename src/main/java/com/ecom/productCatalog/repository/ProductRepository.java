package com.ecom.productCatalog.repository;

import com.ecom.productCatalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>
{
    //find -> select * from product
    //By -> where CategoryId = ? / (categoryId which is passed by user)
    public List<Product> findByCategoryId(Long categoryId);
}
