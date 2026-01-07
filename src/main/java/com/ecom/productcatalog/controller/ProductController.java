/*
    Product Controller packet: handles all the api endpoints of the product side.
    Connects the api endpoints to the database through service layer.
 */
package com.ecom.productcatalog.controller;

import java.util.List;
import com.ecom.productcatalog.model.Product;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.productcatalog.service.ProductService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController // This is using Rest api
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173/")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    // Fetches all the products from the database
    @GetMapping     // maps to the api endpoint
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    // Fetches the specific product from the database using the product id
    @GetMapping("/category/{categoryId}")   // to obtain the category id
    public List<Product> getAllProductsByCategory(@PathVariable Long categoryId){
        return productService.getProductsByCategory(categoryId);
    }    

}
