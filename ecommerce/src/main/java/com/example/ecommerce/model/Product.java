package com.example.ecommerce.model;

import jakarta.persistence.*;


@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;
    private String productName;
    private String color;
    private String size;
}

