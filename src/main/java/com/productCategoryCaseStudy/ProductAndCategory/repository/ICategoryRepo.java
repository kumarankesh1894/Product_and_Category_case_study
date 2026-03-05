package com.productCategoryCaseStudy.ProductAndCategory.repository;

import com.productCategoryCaseStudy.ProductAndCategory.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICategoryRepo extends JpaRepository<Category,Long> {

}
