package com.marketplace.dto.category;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class CategoryResponseDto {
    private Long id;
    private String name;
    private Long parentId;
    private String parentName;
    private List<CategoryResponseDto> children;
}
