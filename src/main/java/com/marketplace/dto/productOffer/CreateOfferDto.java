package com.marketplace.dto.productOffer;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOfferDto {

    private Long productId;
    private Long companyId;

    private double price;
    private int stock;
}
