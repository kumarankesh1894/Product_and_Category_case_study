package com.productCategoryCaseStudy.ProductAndCategory.service;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Category;

import java.util.List;

public interface ICategoryService {
    Category createCategory(Category category);
    List<Category> getAllCategory();
    Category getCategory(Long id);
    void deleteCategory(Long id);
}
