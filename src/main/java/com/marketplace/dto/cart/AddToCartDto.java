package com.marketplace.dto.cart;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AddToCartDto {
    private Long productOfferId;
    private int quantity;
}
