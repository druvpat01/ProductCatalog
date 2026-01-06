/*
    Product Repository: package connects to the Database for product related queries
 */
package com.ecom.productcatalog.repository;

import java.util.List;
import com.ecom.productcatalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // JPA Hibernate understands the requirement of the function by just its name
    // "findByCategoyId" - if you follow this naming convention jpa understands to find by category Id
    List<Product> findByCategoryId(Long categoryId);    
     
}
