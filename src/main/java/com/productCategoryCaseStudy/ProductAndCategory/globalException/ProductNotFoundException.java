package com.productCategoryCaseStudy.ProductAndCategory.globalException;

public class ProductNotFoundException extends RuntimeException{
public ProductNotFoundException(String message){
    super(message);
}
}
