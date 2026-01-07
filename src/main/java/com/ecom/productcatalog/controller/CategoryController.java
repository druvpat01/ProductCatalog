/*
    
    Category Controller packet: handles all the api endpoints of the Category side.
    Connects the api endpoints to the database through service layer.
 */
package com.ecom.productcatalog.controller;

import java.util.List;
import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.service.CategoryService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:5173/")
public class CategoryController {

    private final CategoryService categoryService;

    // Constructor initializes the memeber variable category service
    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    // function connects to the category service and fetches all the Categories
    @GetMapping
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }
}
