package com.marketplace.mapper;

import com.marketplace.dto.order.OrderDto;
import com.marketplace.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "items", ignore = true)
    @Mapping(target = "status", expression = "java(order.getStatus().name())")
    OrderDto toDto(Order order);
}
