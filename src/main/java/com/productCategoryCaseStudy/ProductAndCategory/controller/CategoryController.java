package com.productCategoryCaseStudy.ProductAndCategory.controller;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Category;
import com.productCategoryCaseStudy.ProductAndCategory.service.ICategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final ICategoryService categoryService;
    public CategoryController(ICategoryService categoryService){
        this.categoryService = categoryService;
    }

    @PostMapping("/createCategory")
    public Category createCategory(@RequestBody Category category){
        return categoryService.createCategory(category);
    }
    @GetMapping("/getAllCategory")
    public List<Category> getAllCategories(){
        return categoryService.getAllCategory();
    }
    @GetMapping("/{id}")
    public Category getCategory(@PathVariable Long categoryId){
        return categoryService.getCategory(categoryId);
    }
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long categoryId){
        categoryService.deleteCategory(categoryId);
    }
}
