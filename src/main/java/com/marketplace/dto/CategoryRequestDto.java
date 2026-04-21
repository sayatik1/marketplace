package com.marketplace.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class CategoryRequestDto {
    private String name;
    private Long parentId;
}
