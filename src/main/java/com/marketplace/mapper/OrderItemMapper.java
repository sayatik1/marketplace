package com.marketplace.mapper;

import com.marketplace.dto.order.OrderItemDto;
import com.marketplace.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(source = "productOffer.id", target = "productOfferId")
    @Mapping(source = "productOffer.product.name", target = "productName")
    @Mapping(source = "productOffer.company.name", target = "companyName")
    @Mapping(target = "totalPrice", expression = "java(item.getPrice() * item.getQuantity())")
    OrderItemDto toDto(OrderItem item);

    List<OrderItemDto> toDtoList(List<OrderItem> items);
}
