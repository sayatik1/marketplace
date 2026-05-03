package com.marketplace.mapper;

import com.marketplace.dto.cart.CartItemDto;
import com.marketplace.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartItemMapper {

    @Mapping(source = "productOffer.id", target = "productOfferId")
    @Mapping(source = "productOffer.product.name", target = "productName")
    @Mapping(source = "productOffer.company.name", target = "companyName")
    @Mapping(source = "productOffer.price", target = "price")
    @Mapping(target = "totalPrice", expression = "java(item.getProductOffer().getPrice() * item.getQuantity())")
    CartItemDto toDto(CartItem item);

    List<CartItemDto> toDtoList(List<CartItem> items);
}