package com.productCategoryCaseStudy.ProductAndCategory.repository;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface IProductRepo extends JpaRepository<Product,Long> {
    List<Product> findByProductNameContainingIgnoreCase(String name);
    List<Product> findByCategoryCategoryId(Long categoryId);
}
