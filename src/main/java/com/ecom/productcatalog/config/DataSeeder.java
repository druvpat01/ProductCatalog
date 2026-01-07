/*
    This Package initializes dummy data for our database.

    When the application is run, dummy data is generated and stored in the database,
    and is deleted when the application is stopped.

    Dummpy data is regenerated when the appication reruns.
 */
package com.ecom.productcatalog.config;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;


@Component
public class DataSeeder implements CommandLineRunner {
    // Command line runner helps us run a task when the springboot application runs
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }    

    // this method runs upon the springboot application runs
    @Override
    public void run(String... args) throws Exception{

        // Clear all existing data
        productRepository.deleteAll();
        categoryRepository.deleteAll();


        // Create Category data
        Category electronics = new Category();
        electronics.setName("Electronics");

        Category clothing = new Category();
        clothing.setName("Clothing");

        Category home = new Category();
        home.setName("Home and Kitchen"); 

        // NOTE: this categories are not persistent in our DB yet,
        //  we need to save to make it persistant.
        categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));


        
        // Create Product data
        Product phone = new Product();
        phone.setName("SmartPhone");
        phone.setDescription("Latest model smart phone with amazing features.");
        phone.setImageUrl("https://placehold.co/600x400"); // generally holds the URL to the database where image is stored
        phone.setPrice(599.99);
        phone.setCategory(electronics);

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setDescription("High-performance laptop for work and play.");
        laptop.setImageUrl("https://placehold.co/600x400");
        laptop.setPrice(5999.99);
        laptop.setCategory(electronics);

        Product jacket = new Product();
        jacket.setName("Winter Jacket");
        jacket.setDescription("Warm and cozy winter jacket.");
        jacket.setImageUrl("https://placehold.co/600x400");
        jacket.setPrice(139.99);
        jacket.setCategory(clothing);

        Product blender = new Product();
        blender.setName("Blender");
        blender.setDescription("High-speed blender for smoothies and more.");
        blender.setImageUrl("https://placehold.co/600x400");
        blender.setPrice(89.99);
        blender.setCategory(home);

        productRepository.saveAll(Arrays.asList(phone, laptop, jacket, blender));
    }
    
}
