package com.productCategoryCaseStudy.ProductAndCategory.globalException;

public class CategoryNotFoundException extends RuntimeException{
    public CategoryNotFoundException(String message){
        super(message);
    }
}
