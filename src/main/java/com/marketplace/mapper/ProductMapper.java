package com.marketplace.mapper;

import com.marketplace.dto.ProductRequestDto;
import com.marketplace.dto.ProductResponseDto;
import com.marketplace.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.name", target = "categoryName")
    ProductResponseDto toDto(Product product);

    Product toEntity(ProductRequestDto dto);

    List<ProductResponseDto> toDtoList(List<Product> products);
}
