/*
    Category Service: connects the Category api endpoints to the database
 */
package com.ecom.productcatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.repository.CategoryRepository;

@Service
public class CategoryService {
    // Category Service connects to the category Repository
    private final CategoryRepository categoryRepository;

    // Constructor will initializes the object memeber variable categoryRepository
    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    // returns the list of all Categories
    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }
}
