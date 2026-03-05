package com.productCategoryCaseStudy.ProductAndCategory.service;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Category;
import com.productCategoryCaseStudy.ProductAndCategory.entity.Product;
import com.productCategoryCaseStudy.ProductAndCategory.globalException.CategoryNotFoundException;
import com.productCategoryCaseStudy.ProductAndCategory.globalException.ProductNotFoundException;
import com.productCategoryCaseStudy.ProductAndCategory.repository.ICategoryRepo;
import com.productCategoryCaseStudy.ProductAndCategory.repository.IProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductService implements IProductService{
public final IProductRepo productRepo;
public final ICategoryRepo categoryRepo;




    @Override
    public Product createProduct(Product product, Long categoryId) {
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(()->new CategoryNotFoundException("Category Doesn't exist"));
        product.setCategory(category);
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProduct() {
        return productRepo.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepo.findByCategoryCategoryId(categoryId);
    }

    @Override
    public List<Product> searchProductByName(String productName) {
        return productRepo.findByProductNameContainingIgnoreCase(productName);
    }

    @Override
    public void deleteProduct(Long id) {
            Product product = productRepo.findById(id).orElseThrow(()-> new ProductNotFoundException("Product not found"));
            productRepo.delete(product);
    }
}
