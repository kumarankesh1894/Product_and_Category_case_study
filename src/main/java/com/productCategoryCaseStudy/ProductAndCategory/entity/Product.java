package com.productCategoryCaseStudy.ProductAndCategory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    @NotBlank
    private String productName;
    @Positive
    private double price;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="Category_id", nullable = false)
    private Category category;

}
