/*
    Product Entity: defines the schema of the product entity

    id - Long
    name - string
    description - string
    imageurl - string
    price - double
 */
package com.ecom.productcatalog.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;


@Entity
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private Double price;

    // Product has a ManyToOne relationship with the entity Category.
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

}
