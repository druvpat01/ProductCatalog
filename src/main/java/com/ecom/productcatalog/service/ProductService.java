/*
    Product Service: connects the Product api endpoints to the database
 */
package com.ecom.productcatalog.service;

import org.springframework.stereotype.Service;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.ProductRepository;
import java.util.List;


@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    // this method fetches all the products
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    // this method returns the products by category id
    public List<Product> getProductsByCategory(Long categoryId){
        return productRepository.findByCategoryId(categoryId);
    }
}
