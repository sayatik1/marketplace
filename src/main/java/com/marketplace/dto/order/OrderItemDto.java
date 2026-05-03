package com.marketplace.dto.order;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class OrderItemDto {

    private Long productOfferId;

    private String productName;
    private String companyName;

    private int quantity;
    private double price;

    private double totalPrice;
}