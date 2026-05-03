package com.marketplace.mapper;

import com.marketplace.dto.category.CategoryResponseDto;
import com.marketplace.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {


    @Mapping(source = "parent.id", target = "parentId")
    @Mapping(source = "parent.name", target = "parentName")
    @Mapping(source = "children", target = "children")
    CategoryResponseDto toDto(Category category);



    List<CategoryResponseDto> toDtoList(List<Category> categories);


}
