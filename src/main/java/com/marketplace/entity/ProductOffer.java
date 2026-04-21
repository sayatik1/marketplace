package com.marketplace.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "t_product_offer")
public class ProductOffer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    @ManyToOne
    private Company company;

    private double price;

}
