package com.marketplace.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CategoryResponseDto {
    private Long id;
    private String name;
    private Long parentId;
    private String parentName;
}
