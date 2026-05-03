package com.marketplace.dto.productOffer;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProductOfferDto {

    private Long id;

    private Long productId;
    private String productName;

    private Long companyId;
    private String companyName;

    private double price;
    private int stock;
}
