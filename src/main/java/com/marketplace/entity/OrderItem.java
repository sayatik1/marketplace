package com.marketplace.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_order_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "product_offer_id")
    private ProductOffer productOffer;

    private int quantity;

    private double price;
}
