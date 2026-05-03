package com.marketplace.dto.order;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BuyNowDto {

    private Long productOfferId;
    private int quantity;
}
