package com.marketplace.dto.cart;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CartItemDto {

    private Long id;
    private Long productOfferId;


    private String productName;
    private String companyName;

    private Double price;
    private int quantity;

    private double totalPrice;

}
