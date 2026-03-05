package com.productCategoryCaseStudy.ProductAndCategory.service;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Category;
import com.productCategoryCaseStudy.ProductAndCategory.globalException.CategoryNotFoundException;
import com.productCategoryCaseStudy.ProductAndCategory.repository.ICategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService{
    private final ICategoryRepo categoryRepo;

    @Override
    public Category createCategory(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    public List<Category> getAllCategory() {
        return categoryRepo.findAll();
    }

    @Override
    public Category getCategory(Long id) {
        return categoryRepo.findById(id)
                .orElseThrow(()-> new CategoryNotFoundException("Category not found"));
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = getCategory(id);
        categoryRepo.delete(category);
    }
}
