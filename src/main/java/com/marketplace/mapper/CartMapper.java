package com.marketplace.mapper;

import com.marketplace.dto.cart.CartDto;
import com.marketplace.entity.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {

    @Mapping(target = "items", ignore = true)
    @Mapping(target = "totalPrice", ignore = true)
    CartDto toDto(Cart cart);
}