package com.productCategoryCaseStudy.ProductAndCategory.service;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Category;
import com.productCategoryCaseStudy.ProductAndCategory.entity.Product;

import java.util.List;

public interface IProductService {
    Product createProduct(Product product, Long categoryId);
    List<Product> getAllProduct();
    List<Product> getProductsByCategory(Long categoryId);
    List<Product> searchProductByName(String productName);

    void deleteProduct(Long id);
}
