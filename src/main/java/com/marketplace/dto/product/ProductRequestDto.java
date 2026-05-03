package com.marketplace.dto.product;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProductRequestDto {
    private String name;
    private String description;

    private Long categoryId;
}
