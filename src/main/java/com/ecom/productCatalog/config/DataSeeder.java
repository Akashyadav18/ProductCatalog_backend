package com.ecom.productCatalog.config;

import com.ecom.productCatalog.model.Category;
import com.ecom.productCatalog.model.Product;
import com.ecom.productCatalog.repository.CategoryRepository;
import com.ecom.productCatalog.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;

import java.util.Arrays;

@Controller
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {
        //When Appln started clear all existing data
//        productRepository.deleteAll();
//        categoryRepository.deleteAll();

        if(categoryRepository.count() == 0 && productRepository.count() == 0) {
            //Create Category
            Category electronics = new Category();
            electronics.setName("Electronics");

            Category clothing = new Category();
            clothing.setName("Clothing");

            Category home = new Category();
            home.setName("Home and Kitchen");

            categoryRepository.saveAll(Arrays.asList(electronics,clothing,home));

            //create Products
            Product phone = new Product();
            phone.setName("SmartPhone");
            phone.setDescription("Latest Model smartPhone with Amazing feature");
            phone.setImageUrl("https://placehold.co/600x400");
            phone.setPrice(599.99);
            phone.setCategory(electronics);

            Product laptop = new Product();
            laptop.setName("SmartLaptop");
            laptop.setDescription("High-performing laptop for work and play");
            laptop.setImageUrl("https://placehold.co/600x400");
            laptop.setPrice(999.99);
            laptop.setCategory(electronics);

            Product jacket = new Product();
            jacket.setName("Winter Jacket");
            jacket.setDescription("Warm and cozy jacket for winter");
            jacket.setImageUrl("https://placehold.co/600x400");
            jacket.setPrice(119.99);
            jacket.setCategory(clothing);

            Product mixer = new Product();
            mixer.setName("Mixer");
            mixer.setDescription("High Speed and smooth");
            mixer.setImageUrl("https://placehold.co/600x400");
            mixer.setPrice(79.99);
            mixer.setCategory(home);

            productRepository.saveAll(Arrays.asList(phone,laptop,jacket,mixer));
        }
    }
}
