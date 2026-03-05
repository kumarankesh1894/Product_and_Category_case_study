package com.productCategoryCaseStudy.ProductAndCategory.controller;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Product;
import com.productCategoryCaseStudy.ProductAndCategory.service.IProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final IProductService productService;

    public ProductController(IProductService productService){
        this.productService = productService;
    }
    @PostMapping("/{categoryId}")
    public Product createProduct(@RequestBody Product product, @PathVariable Long categoryId){
        return productService.createProduct(product,categoryId);
    }

    @GetMapping("/getAllproduct")
    public List<Product> getAllProducts(){
        return productService.getAllProduct();
    }

    @GetMapping("category/{categoryId}")
    public List<Product> getProductsByCategory(Long categoryId){
        return productService.getProductsByCategory(categoryId);
    }
    @DeleteMapping("/id")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }
}
